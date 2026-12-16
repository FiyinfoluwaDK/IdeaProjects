import java.util.ArrayList;
import java.util.List;

public class Diary {

    private String username;
    private String password;
    private boolean isLocked;
    private List<Entry> entries;

    public Diary(String username, String password) {

        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }

        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }

        this.username = username;
        this.password = password;
        isLocked = true;
        entries = new ArrayList<>();
    }

    public void unlockDiary(String password) {

        if (!this.password.equals(password)) {
            throw new IllegalArgumentException("Incorrect password.");
        }

        isLocked = false;
    }

    public void lockDiary() {
        isLocked = true;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void createEntry(String title, String body) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked.");
        }

        int id = 1;

        for (Entry entry : entries) {
            if (entry.getId() >= id) {
                id = entry.getId() + 1;
            }
        }

        Entry entry = new Entry(id, title, body);
        entries.add(entry);
    }

    public void deleteEntry(int id) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked.");
        }

        Entry entry = findEntryById(id);
        entries.remove(entry);
    }

    public Entry findEntryById(int id) {

        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }

        throw new IllegalArgumentException("Entry not found.");
    }

    public void updateEntry(int id, String title, String body) {

        if (isLocked) {
            throw new IllegalStateException("Diary is locked.");
        }

        Entry entry = findEntryById(id);
        entry.update(title, body);
    }

    public List<Entry> getEntries() {
        return entries;
    }

    public String getUsername() {
        return username;
    }
}