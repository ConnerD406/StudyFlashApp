import java.util.*;

public class StudyFlashApp {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        AppState st = new AppState();
        st.load();

        boolean run = true;
        while (run) {
            System.out.println("1 Add card");
            System.out.println("2 List cards");
            System.out.println("3 Study");
            System.out.println("4 Undo");
            System.out.println("0 Exit");
            String c = in.nextLine();

            if (c.equals("1")) {
                System.out.print("Term ");
                String t = in.nextLine();
                System.out.print("Definition ");
                String d = in.nextLine();
                System.out.print("Difficulty 1 to 5 ");
                int diff = Integer.parseInt(in.nextLine());
                System.out.print("Tags separated by comma ");
                Set<String> tags = Set.of(in.nextLine().split(","));
                st.addNewCard(t, d, diff, tags, true);
            }

            else if (c.equals("2")) {
                for (Flashcard f : st.allCards) System.out.println(f);
            }

            else if (c.equals("3")) {
                Flashcard f = st.getDue();
                if (f == null) {
                    System.out.println("No due cards");
                } else {
                    System.out.println("Term " + f.term);
                    in.nextLine();
                    System.out.println("Definition " + f.definition);
                    System.out.print("Grade 1 to 5 ");
                    int g = Integer.parseInt(in.nextLine());
                    st.grade(f, g, true);
                }
            }

            else if (c.equals("4")) {
                if (!st.undo()) System.out.println("Nothing to undo");
            }

            else if (c.equals("0")) {
                run = false;
            }
        }

        st.save();
        System.out.println("Saved goodbye");
    }
}
