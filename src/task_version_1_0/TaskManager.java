package task_version_1_0;

import java.util.HashMap;

public class TaskManager {
    private static Integer unicID = 1;

    HashMap<Integer, Task> tasks = new HashMap<>();
    HashMap<Integer, Subtask> subtasks = new HashMap<>();
    HashMap<Integer, Epic> epics= new HashMap<>();


    public void updateTasks(Task task) {
        tasks.put(task.getId(), task);
        subtasks.put(task.getId(), (Subtask) task);
        epics.put(task.getId(), (Epic) task);
    }

    public void listTask() {

    }

    public void delete() {

    }

    public static int getId() {
       return  unicID++;
    }

    public void create() {

    }

    public void removeIdTasks() {

    }

}
