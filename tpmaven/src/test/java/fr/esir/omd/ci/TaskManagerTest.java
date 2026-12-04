package fr.esir.omd.ci;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * Tests unitaires pour la classe TaskManager.
 */
public class TaskManagerTest {

    private TaskManager taskManager;

    @BeforeEach
    public void setUp() {
        taskManager = new TaskManager();
    }

    @Test
    public void testAddTask() {
        Task task = new Task("Faire le TP Maven", "Configurer pom.xml et JUnit", false);
        taskManager.addTask(task);

        List<Task> tasks = taskManager.getTasks();
        assertEquals(1, tasks.size(), "La liste doit contenir exactement 1 tâche.");
        assertEquals("Faire le TP Maven", tasks.get(0).getTitle());
    }

    @Test
    public void testGetTasks() {
        Task task = new Task("Tester liste de tâches", "Vérifier la couverture", false);
        taskManager.addTask(task);
        List<Task> tasks = taskManager.getTasks();
        assertEquals(1, tasks.size(), "La liste doit contenir au moins 1 tâche.");
    }
}

