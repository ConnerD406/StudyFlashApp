public class AddCardAction implements Action {

    // added card id
    int id;

    public AddCardAction(int id) {
        this.id = id;
    }

    public void undo(AppState s) {
        s.removeCard(id, false);
    }
}
