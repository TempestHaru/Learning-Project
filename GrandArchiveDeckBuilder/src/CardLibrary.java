import java.io.*;
import java.util.*;

public class CardLibrary {
    private List<Card> cards;

    public CardLibrary(String filePath) {
        cards = new ArrayList<>();
        loadCardsFromFile(filePath);
    }

    private void loadCardsFromFile(String filePath) {
        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty()) {
                    // Split the line into name, type, and details
                    String[] parts = line.split(",", 3);
                    if (parts.length == 3) {
                        String name = parts[0].trim();
                        String type = parts[1].trim();
                        String details = parts[2].trim();
                        cards.add(new Card(name, type, details));
                    } else {
                        System.err.println("Invalid line format: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public boolean isCardInLibrary(String name) {
        for (Card card : cards) {
            if (card.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    public String getCardDetails(String name) {
        for (Card card : cards) {
            if (card.getName().equalsIgnoreCase(name)) {
                return card.getDetails();
            }
        }
        return "Card not found in library.";
    }

    public String getCardType(String name) {
        for (Card card : cards) {
            if (card.getName().equalsIgnoreCase(name)) {
                return card.getType();
            }
        }
        return "Unknown";
    }
}
