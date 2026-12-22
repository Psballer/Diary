import java.util.ArrayList;
import java.util.List;

public class Diary {

    private String username;
    private String password;
    boolean isLocked;
    private List<Entry> entries = new ArrayList<>();
    private int nextEntryId = 1;

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = false;
        this.entries = new ArrayList<>();
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void unlock() {
        isLocked = false;

    }

    public void lock() {
        isLocked = true;

    }

    public void createEntry(String title, String body) {
        entries.add(new Entry(nextEntryId, title, body));
        nextEntryId++;
    }

    public Entry findEntryById(int id) {
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        return null;

    }
    public int numberOfEntries(){
        return entries.size();
    }
}