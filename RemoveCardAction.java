public class RemoveCardAction implements Action {

    // removed card
    Flashcard card;

    public RemoveCardAction(Flashcard card) {
        this.card = card;
    }

    public void undo(AppState s) {
        s.addCard(card, false);
    }
}
