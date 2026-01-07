import java.time.LocalDateTime;
import java.util.Set;

public class Flashcard implements Comparable<Flashcard> {

    // flashcard data
    int id;
    String term;
    String definition;
    int difficulty;
    Set<String> tags;
    LocalDateTime nextReviewTime;

    public Flashcard(int id, String term, String definition, int difficulty, Set<String> tags, LocalDateTime nextReviewTime) {
        this.id = id;
        this.term = term;
        this.definition = definition;
        this.difficulty = difficulty;
        this.tags = tags;
        this.nextReviewTime = nextReviewTime;
    }

    public int compareTo(Flashcard other) {
        // sort by next review
        return this.nextReviewTime.compareTo(other.nextReviewTime);
    }

    public String toFileString() {
        // save line
        return id + "|" + term + "|" + definition + "|" + difficulty + "|" + nextReviewTime + "|" + String.join(",", tags);
    }

    public static Flashcard fromFileString(String line) {
        // load line
        String[] p = line.split("\\|", -1);
        int id = Integer.parseInt(p[0]);
        String term = p[1];
        String def = p[2];
        int diff = Integer.parseInt(p[3]);
        LocalDateTime time = LocalDateTime.parse(p[4]);
        Set<String> tags = Set.of(p[5].split(","));
        return new Flashcard(id, term, def, diff, tags, time);
    }

    public String toString() {
        return "ID " + id + " Term " + term + " Difficulty " + difficulty + " Next " + nextReviewTime + " Tags " + tags;
    }
}
