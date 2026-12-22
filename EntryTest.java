import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EntryTest {

    @Test
    public void testThatEntryIsCreated(){
        Entry entry = new Entry(1,"First entry", "Yesterday was my Birthday");
        assertNotNull(entry);

    }

    @Test
    public void testThatEntryNowHasAnId(){
        Entry entry = new Entry(1,"First entry", "Yesterday was my Birthday");
        assertEquals(1,entry.getId());
    }

    @Test
    public void testThatEntryNowHasTitle(){
        Entry entry = new Entry(1, "First entry", "Yesterday was my birthday");
        assertEquals("First entry", entry.getTitle());
    }

    @Test
    public void testThatEntryNowHasBody(){
        Entry entry = new Entry(1, "First entry", "Yesterday was my birthday");
        assertEquals("Yesterday was my birthday", entry.getBody());

    }

    @Test
    public void testThatEntryDateIsCreated(){
        Entry entry = new Entry(1, "First entry", "Yesterday was my birthday");
        assertNotNull(entry.getDateCreated());
    }
}
