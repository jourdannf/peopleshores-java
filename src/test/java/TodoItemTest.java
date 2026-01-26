import org.junit.jupiter.api.Test;
import org.mallon.TodoItem;
import org.mallon.TodoList;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    public void initialCompleteTask() {
        TodoItem i = new TodoItem("Test");

        assertFalse(i.isComplete());
    }

    @Test
    public void completeTask() {
        TodoItem i = new TodoItem("Test");
        assertTrue(i.setComplete());
        assertTrue(i.isComplete());
    }

    @Test
    public void undoCompleteTask() {
        TodoItem i = new TodoItem("Test");
        i.setComplete();
        assertFalse(i.setComplete());
        assertTrue(i.isComplete());
    }

    @Test
    public void addTodoList() {
        TodoList l = new TodoList("Test");
        assertTrue(l.addTodo(new TodoItem("Task")));

    }

    @Test
    public void getAllTodos() {
        TodoList l = new TodoList("Test");
        l.addTodo(new TodoItem("Task"));

        Iterator<TodoItem> toDoItems = l.getTodos().iterator();

        assertTrue(toDoItems.hasNext());
        assertEquals("Task", toDoItems.next().getTitle());
    }

    @Test
    public void getCompleteTodos() {

    }

    @Test
    public void getIncompleteTodos() {

    }
    
}
