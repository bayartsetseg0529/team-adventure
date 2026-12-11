/**
 * Parser — тоглогчийн бичсэн мөрийг команд болгоно.
 */
public class Parser {

    /**
     * "go east" → Command("go", "east"); "look" → Command("look", null); хоосон мөр → Command(null, null).
     * TODO: мөрийг trim, toLowerCase хийгээд split(" +")-оор үг болго.
     */
    
    public Command parse(String line) {
        if (line == null || line.trim().isEmpty()) {
            return new Command(null, null);
        }
        String[] words = line.trim().toLowerCase().split(" +");
        String commandWord = words[0];
        String secondWord = null;
        if (words.length > 1) {
            secondWord = words[1];
        }
        return new Command(commandWord, secondWord);
    }
}
