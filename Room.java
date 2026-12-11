
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Room — адал явдлын нэг өрөө: тайлбар, гарцууд ба эд зүйлс.
 * Гарц бүр: чиглэл ("north", "east", ...) → хөрш өрөө.
 */
public class Room {
    private String description;
    private HashMap<String, Room> exits;
    private ArrayList<Item> items;

    public Room(String roomDescription) {
        description = roomDescription;
        exits = new HashMap<>();
        items = new ArrayList<>();
    }

    public String getDescription() {
        return description;
    }

    public void setExit(String direction, Room neighbor) {
        exits.put(direction, neighbor);
    }

    public Room getExit(String direction) {
        return exits.get(direction);
    }

    public String getExitString() {
        String text = "Гарц:";
        String[] order = {"north", "east", "south", "west"};
        for (String direction : order) {
            if (exits.containsKey(direction)) {
                text = text + " " + direction;
            }
        }
        return text;
    }

    /** Өрөөнд эд зүйл нэмнэ. */
    public void addItem(Item item) {
        items.add(item);
    }

    /** Өрөөнд байгаа эд зүйлсийн нэрийг буцаана. */
    public String getItemString() {
        String text = "Эд зүйл:";
        for (Item item : items) {
            text = text + " " + item.getName();
        }
        return text;
    }

    /** Нэрээр нь эд зүйлийг өрөөнөөс гаргана. */
    public Item removeItem(String name) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getName().equals(name)) {
                return items.remove(i);
            }
        }
        return null;
    }

    public String getLongDescription() {
        String text = "Чи " + description + " байна.\n" + getExitString();
        if (!items.isEmpty()) {
            text = text + "\n" + getItemString();
        }
        return text;
    }
}

