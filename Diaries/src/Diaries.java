import java.util.ArrayList;
import java.util.List;

public class Diaries {

    private List<Diary> diaries;

    public Diaries() {
        diaries = new ArrayList<>();
    }

    public void add(String username, String password) {

        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }

        if (findByUsername(username) != null) {
            throw new IllegalArgumentException("Username already exists.");
        }

        Diary diary = new Diary(username, password);
        diaries.add(diary);
    }

    public Diary findByUsername(String username) {

        for (Diary diary : diaries) {

            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }

        return null;
    }

    public void delete(String username, String password) {

        Diary diary = findByUsername(username);

        if (diary == null) {
            throw new IllegalArgumentException("Diary not found.");
        }

        diary.unlockDiary(password);
        diaries.remove(diary);
    }
}