public class Card {
    private String name;
    private String type;
    private String details;

    public Card(String name, String type, String details) {
        this.name = name;
        this.type = type;
        this.details = details;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getDetails() {
        return details;
    }

    @Override
    public String toString() {
        return name;
    }
}
