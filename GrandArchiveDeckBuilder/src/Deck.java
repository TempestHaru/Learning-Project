import java.util.*;

public class Deck {
    private int limit;
    private List<Card> cards;
    private CardLibrary library;

    public Deck(int limit, CardLibrary library) {
        this.limit = limit;
        this.cards = new ArrayList<>();
        this.library = library;
    }

    // Adds a card to the deck if it exists in the library and the limit is not reached
    public boolean addCard(String cardName) {
        if (library.isCardInLibrary(cardName) && cards.size() < limit) {
            String type = library.getCardType(cardName);
            String details = library.getCardDetails(cardName);
            cards.add(new Card(cardName, type, details));
            return true;
        }
        return false;
    }

    public boolean removeCard(String name) {
        return cards.removeIf(card -> card.getName().equalsIgnoreCase(name));
    }
    public void displayDeck() {
        if (cards.isEmpty()) {
            System.out.println("The deck is empty.");
        } else {
            for (Card card : cards) {
                System.out.println(card);
            }
        }
    }
}
