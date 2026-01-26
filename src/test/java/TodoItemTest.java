import org.junit.jupiter.api.Test;
import org.mallon.TodoItem;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TodoItemTest {
    @Test
    public void createNoDescription() {
        TodoItem i = new TodoItem("Test");
        assertEquals("", i.getDescription());
    }

    @Test
    public void addDescription() {
        TodoItem i = new TodoItem("Test");
        i.setDescription("My New Todo");
        assertEquals("My New Todo", i.getDescription());
    }

    @Test
    public void addTitleDescription() {
        TodoItem i = new TodoItem("Test");
        i.setDescription("Test");
        assertEquals("", i.getDescription());
    }
    
}
