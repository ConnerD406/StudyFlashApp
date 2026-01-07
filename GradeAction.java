import java.time.LocalDateTime;

public class GradeAction implements Action {

    // old grade data
    int id;
    LocalDateTime oldTime;
    int oldDiff;

    public GradeAction(int id, LocalDateTime oldTime, int oldDiff) {
        this.id = id;
        this.oldTime = oldTime;
        this.oldDiff = oldDiff;
    }

    public void undo(AppState s) {
        Flashcard c = s.findCard(id);
        if (c != null) {
            c.nextReviewTime = oldTime;
            c.difficulty = oldDiff;
            s.rebuildQueue();
        }
    }
}
