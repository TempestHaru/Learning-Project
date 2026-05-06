import java.util.Scanner;

public class DeckBuilderApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String filePath = "ListCard.txt"; // Path to the card data file
        CardLibrary library = new CardLibrary(filePath);
        Deck mainDeck = new Deck(50, library); // Main deck with 50 card limit
        MaterialDeck materialDeck = new MaterialDeck(12, library); // Material deck with 12 card limit

        while (true) {
            prompt();
            int choice = scanner.nextInt();
            final int ADD = 1;
            final int REMOVE = 2;
            final int DISPLAY = 3;
            final int SEARCH = 4;
            final int QUIT = 5;


            if (choice == ADD) {
                System.out.println("\n--- Choose which Deck to add card into ---");
                System.out.println("1. Add Card to Main Deck");
                System.out.println("2. Add Card to Material Deck");
                int deckToAdd = scanner.nextInt();
                if (deckToAdd == 1) {
                    System.out.print("Enter card name to add to Main Deck: ");
                    String mainCardName = scanner.next();
                    if (mainDeck.addCard(mainCardName)) {
                        System.out.println("\n--- Enter number of copies to add ---");
                        int quantity = scanner.nextInt();
                        if (quantity <= 4){
                            for (int i = 0; i < quantity-1; i++) {
                                mainDeck.addCard(mainCardName);
                            }
                            System.out.println("Card added to Main Deck!");
                        }
                        if (quantity > 4){
                            System.out.println("Can not add more than 4 copies!");
                        }
                    } else {
                        System.out.println("Cannot add card to Main Deck.");
                    }
                }
                if (deckToAdd == 2) {
                        System.out.print("Enter card name to add to Material Deck: ");
                        String materialCardName = scanner.next();
                        if (materialDeck.addCard(materialCardName)) {
                            System.out.println("Card added to Material Deck!");
                        } else {
                            System.out.println("Cannot add card to Material Deck.");
                        }
                }
            }

            if (choice == REMOVE) {
                System.out.println("\n--- Choose which Deck to remove card from ---");
                System.out.println("1. Remove Card from Main Deck");
                System.out.println("2. Remove Card from Material Deck");
                int removeFrom = scanner.nextInt();
                if (removeFrom == 1) {
                    System.out.print("Enter card name to remove from Main Deck: ");
                    String removeMainCard = scanner.next();
                    if (mainDeck.removeCard(removeMainCard)) {
                        System.out.println("Card removed from Main Deck!");
                    } else {
                        System.out.println("Card not found in Main Deck.");
                    }
                }
                if(removeFrom == 2) {
                        System.out.print("Enter card name to remove from Material Deck: ");
                        String removeMaterialCard = scanner.next();
                        if (materialDeck.removeCard(removeMaterialCard)) {
                            System.out.println("Card removed from Material Deck!");
                        } else {
                            System.out.println("Card not found in Material Deck.");
                        }
                }
            }
            if (choice == DISPLAY) {
                    System.out.println("--- Main Deck ---");
                    mainDeck.displayDeck();
                    System.out.println("--- Material Deck ---");
                    materialDeck.displayDeck();
            }

            if (choice == SEARCH) {
                    System.out.print("Enter card name to search in library: ");
                    String cardName = scanner.next();
                    String type = library.getCardType(cardName);
                    String details = library.getCardDetails(cardName);
                    System.out.println("Card name: '" + cardName + "', type: '" + type + "', details: '" + details + "'}");
            }
            if (choice == QUIT) {
                    System.out.println("Exiting... Goodbye!");
                    scanner.close();
                    return;
            }

        }
    }
    public static void prompt(){
        System.out.println("\n--- Deck Builder Menu ---");
        System.out.println("1. Add Card to a Deck");
        System.out.println("2. Remove Card from a Deck");
        System.out.println("3. View Deck");
        System.out.println("4. Search for a card");
        System.out.println("5. Exit");
        System.out.print("Choose an option: ");
    }
}









