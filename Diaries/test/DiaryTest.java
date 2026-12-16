import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    @Test
    public void testCreateANewDiary() {

        Diary diary = new Diary("Fiyin", "1234");

        assertEquals("Fiyin", diary.getUsername());
        assertTrue(diary.isLocked());
    }

    @Test
    public void testUnlockTheDiary() {

        Diary diary = new Diary("Fiyin", "1234");

        diary.unlockDiary("1234");

        assertFalse(diary.isLocked());
    }

    @Test
    public void testIfIncorrectPasswordWorks() {

        Diary diary = new Diary("Fiyin", "1234");

        assertThrows(IllegalArgumentException.class, () -> {
            diary.unlockDiary("wrong");
        });
    }

    @Test
    public void testUnlockAndLockDiary() {

        Diary diary = new Diary("Fiyin", "1234");

        diary.unlockDiary("1234");
        diary.lockDiary();

        assertTrue(diary.isLocked());
    }

    @Test
    public void testCreateOneNewEntry() {

        Diary diary = new Diary("Fiyin", "1234");

        diary.unlockDiary("1234");
        diary.createEntry("My Day", "Today was great.");

        assertEquals("My Day", diary.findEntryById(1).getTitle());
    }

    @Test
    public void testCreateEntryWhileLocked() {

        Diary diary = new Diary("Fiyin", "1234");

        assertThrows(IllegalStateException.class, () -> {
            diary.createEntry("My Day", "Today was great.");
        });
    }

    @Test
    public void testUpdateAnOldEntry() {

        Diary diary = new Diary("Fiyin", "1234");

        diary.unlockDiary("1234");
        diary.createEntry("Old Title", "Old Body");

        diary.updateEntry(1, "New Title", "New Body");

        assertEquals("New Title", diary.findEntryById(1).getTitle());
        assertEquals("New Body", diary.findEntryById(1).getBody());
    }

    @Test
    public void testDeleteAnEntry() {

        Diary diary = new Diary("Fiyin", "1234");

        diary.unlockDiary("1234");
        diary.createEntry("My Day", "Today was great.");

        diary.deleteEntry(1);

        assertThrows(IllegalArgumentException.class, () -> {
            diary.findEntryById(1);
        });
    }

    @Test
    public void testAddDiaryToDiaries() {

        Diaries diaries = new Diaries();

        diaries.add("Fiyin", "1234");

        assertNotNull(diaries.findByUsername("Fiyin"));
    }

    @Test
    public void testAddAndDeleteADiary() {

        Diaries diaries = new Diaries();

        diaries.add("Fiyin", "1234");
        diaries.delete("Fiyin", "1234");

        assertNull(diaries.findByUsername("Fiyin"));
    }

    @Test
    public void testAddDuplicateUsername() {

        Diaries diaries = new Diaries();

        diaries.add("Fiyin", "1234");

        assertThrows(IllegalArgumentException.class, () -> {
            diaries.add("Fiyin", "5678");
        });
    }
}