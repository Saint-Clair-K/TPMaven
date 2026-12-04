package fr.esir.omd.ci;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TaskManager {
    private List<Task> tasks;
    private static final Logger logger = LoggerFactory.getLogger(TaskManager.class);

    /**
     * Constructeur de la classe TaskManager.
     * Initialise la liste des tâches.
     */
    public TaskManager() {
        tasks = new ArrayList<>();
    }
    
    /**
     * Ajoute une tâche à la liste des tâches.
     * @param task La tâche à ajouter.
     */
    public void addTask(Task task) {
        tasks.add(task);
        logger.info("Nouvelle tache ajoutee {}", task.getTitle());
    }
 /**
  * Code mort : Compte le nombre de fois qu'une tâche est présente dans la liste.
  * @param task
  */
    public void countTask(Task task) {
            for (Task t : tasks) {
                if (t.equals(task)) {
                    logger.info("La tache {} est presente dans la liste", task.getTitle());
                    return;
                }
            }
            logger.warn("La tache {} n'est pas presente dans la liste", task.getTitle());
    }

    /**
     * Récupère la liste des tâches.
     * @return La liste des tâches.
     */
    public List<Task> getTasks() {
        logger.debug("Recuperation de la liste des {} taches", tasks.size());
        return tasks;
    }

   /**
    * doublon de code : Récupère la liste des tâches.
    * @return
    */
    public List<Task> getTask() {
        logger.debug("Recuperation de la liste des {} taches", tasks.size());
        return tasks;
    }
}
