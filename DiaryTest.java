
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {
    @Test
    public void testThatDiaryIsCreated() {
        Diary diary = new Diary("sam", "2005");
        assertNotNull(diary);
    }

    @Test
    public void testThatDiaryIsUnlocked() {
        Diary diary = new Diary("sam", "2005");
        assertFalse(diary.isLocked);
    }

    @Test
    public void testThatDiaryCanBeLocked() {
        Diary diary = new Diary("sam", "2005");
        diary.lock();
        assertTrue(diary.isLocked);
    }

    @Test
    public void testThatDiaryCanCreateEntry(){
        Diary diary = new Diary("sam", "2005");
        diary.createEntry("First entry", "Yesterday was my birthday");
        Entry entry = diary.findEntryById(1);
        assertNotNull(entry);
        assertEquals("First entry", entry.getTitle());
        assertEquals("Yesterday was my birthday", entry.getBody());
    }

    @Test
    public void testThatTheNumberOfEntiresIncreasesWhenYouAddMoreThanOne(){
        Diary diary = new Diary("sam", "2005");
        diary.createEntry("First entry", "Yesterday was my birthday");
        diary.createEntry("Second entry", "Yesterday was my birthday");

        assertEquals(2, diary.numberOfEntries());
    }


}