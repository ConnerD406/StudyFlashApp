import java.time.LocalDateTime;

public class ReviewEvent {

    // review data
    int cardId;
    LocalDateTime time;
    int grade;

    public ReviewEvent(int cardId, LocalDateTime time, int grade) {
        this.cardId = cardId;
        this.time = time;
        this.grade = grade;
    }

    public String toFileString() {
        return cardId + "|" + time + "|" + grade;
    }

    public static ReviewEvent fromFileString(String line) {
        String[] p = line.split("\\|");
        return new ReviewEvent(Integer.parseInt(p[0]), LocalDateTime.parse(p[1]), Integer.parseInt(p[2]));
    }

    public String toString() {
        return "Review card " + cardId + " time " + time + " grade " + grade;
    }
}
