import org.junit.jupiter.api.Test;
import org.mallon.TodoItem;
import org.mallon.TodoList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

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
        TodoItem item1 = new TodoItem("Task 1");
        TodoItem item2 = new TodoItem("Task 2");
        l.addTodo(item1);
        l.addTodo(item2);
        List<TodoItem> expectedItems = Arrays.asList(item1, item2);

        List<TodoItem> items = new ArrayList<>();
        l.getAllTodos().forEach(items::add);

        assertArrayEquals(expectedItems.toArray(), items.toArray());
    }

    @Test
    public void getCompleteTodos() {
        TodoList l = new TodoList("Test");
        TodoItem task1 = new TodoItem("Task 1");
        TodoItem task2 = new TodoItem("Task 2");
        TodoItem task3 = new TodoItem("Task 3");

        task2.setComplete();
        task3.setComplete();

        l.addTodo(task1);
        l.addTodo(task2);
        l.addTodo(task3);

        for (TodoItem item : l.getTodos(true)) {
            assertTrue(item.isComplete());
        }

    }

    @Test
    public void getIncompleteTodos() {
        TodoList l = new TodoList("Test");
        TodoItem task1 = new TodoItem("Task 1");
        TodoItem task2 = new TodoItem("Task 2");
        TodoItem task3 = new TodoItem("Task 3");

        task2.setComplete();
        task3.setComplete();

        l.addTodo(task1);
        l.addTodo(task2);
        l.addTodo(task3);

        for (TodoItem item : l.getTodos(false)) {
            assertFalse(item.isComplete());
        }
    }

    @Test
    public void getDefaultTodos() {
        TodoList l = new TodoList("Test");
        TodoItem task1 = new TodoItem("Task 1");
        TodoItem task2 = new TodoItem("Task 2");
        TodoItem task3 = new TodoItem("Task 3");

        task2.setComplete();
        task3.setComplete();

        l.addTodo(task1);
        l.addTodo(task2);
        l.addTodo(task3);

        for (TodoItem item : l.getTodos()) {
            assertFalse(item.isComplete());
        }
    }
    
}
