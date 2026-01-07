import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class AppState {

    // core data
    List<Flashcard> allCards = new ArrayList<>();
    Map<String, List<Flashcard>> tagMap = new HashMap<>();
    PriorityQueue<Flashcard> dueQueue = new PriorityQueue<>();
    Stack<Action> undoStack = new Stack<>();
    List<ReviewEvent> log = new ArrayList<>();

    int nextId = 1;

    public Flashcard addNewCard(String term, String def, int diff, Set<String> tags, boolean record) {
        Flashcard c = new Flashcard(nextId++, term, def, diff, tags, LocalDateTime.now());
        addCard(c, record);
        return c;
    }

    public void addCard(Flashcard c, boolean record) {
        allCards.add(c);
        for (String t : c.tags) {
            tagMap.putIfAbsent(t, new ArrayList<>());
            tagMap.get(t).add(c);
        }
        dueQueue.add(c);
        if (record) undoStack.push(new AddCardAction(c.id));
    }

    public Flashcard findCard(int id) {
        for (Flashcard c : allCards) if (c.id == id) return c;
        return null;
    }

    public Flashcard removeCard(int id, boolean record) {
        Flashcard c = findCard(id);
        if (c == null) return null;
        allCards.remove(c);
        for (List<Flashcard> list : tagMap.values()) list.remove(c);
        rebuildQueue();
        if (record) undoStack.push(new RemoveCardAction(c));
        return c;
    }

    public void rebuildQueue() {
        dueQueue.clear();
        dueQueue.addAll(allCards);
    }

    public Flashcard getDue() {
        if (dueQueue.isEmpty()) return null;
        Flashcard top = dueQueue.peek();
        if (top.nextReviewTime.isAfter(LocalDateTime.now())) return null;
        return top;
    }

    public void grade(Flashcard c, int g, boolean record) {
        LocalDateTime oldTime = c.nextReviewTime;
        int oldDiff = c.difficulty;

        c.difficulty = g;
        if (g == 1) c.nextReviewTime = LocalDateTime.now().plusMinutes(10);
        else if (g == 2) c.nextReviewTime = LocalDateTime.now().plusHours(1);
        else if (g == 3) c.nextReviewTime = LocalDateTime.now().plusDays(1);
        else if (g == 4) c.nextReviewTime = LocalDateTime.now().plusDays(3);
        else c.nextReviewTime = LocalDateTime.now().plusDays(7);

        log.add(new ReviewEvent(c.id, LocalDateTime.now(), g));
        rebuildQueue();

        if (record) undoStack.push(new GradeAction(c.id, oldTime, oldDiff));
    }

    public boolean undo() {
        if (undoStack.isEmpty()) return false;
        undoStack.pop().undo(this);
        return true;
    }

    // file save
    public void save() {
        try (PrintWriter p = new PrintWriter("cards.txt")) {
            for (Flashcard c : allCards) p.println(c.toFileString());
        } catch (Exception e) {}
        try (PrintWriter p = new PrintWriter("review.txt")) {
            for (ReviewEvent r : log) p.println(r.toFileString());
        } catch (Exception e) {}
    }

    // file load
    public void load() {
        File f = new File("cards.txt");
        if (f.exists()) {
            try (BufferedReader b = new BufferedReader(new FileReader(f))) {
                String line;
                while ((line = b.readLine()) != null) {
                    Flashcard c = Flashcard.fromFileString(line);
                    addCard(c, false);
                }
            } catch (Exception e) {}
        }

        File f2 = new File("review.txt");
        if (f2.exists()) {
            try (BufferedReader b = new BufferedReader(new FileReader(f2))) {
                String line;
                while ((line = b.readLine()) != null) {
                    log.add(ReviewEvent.fromFileString(line));
                }
            } catch (Exception e) {}
        }
    }
}
