package task_version_1_0;

import java.util.ArrayList;
import java.util.HashMap;

public class TaskManager {
    private static Integer unicID = 1;

    HashMap<Integer, Task> tasks = new HashMap<>();
    HashMap<Integer, Subtask> subtasks = new HashMap<>();
    HashMap<Integer, Epic> epics= new HashMap<>();


    public void update(Task task) {
        tasks.put(task.getId(), task);
        subtasks.put(task.getId(), (Subtask) task);
        epics.put(task.getId(), (Epic) task);

    }

    public ArrayList getTasks() { // это будет list
        return
    }

    public void getTask() {

    }

    public void getSubtasks() {


    }

    public void getEpic() {

    }


    public void delete() {

    }

    public static int getById() {
       return  unicID++;
    }

    public void create() {

    }

    public void deleteById() {

    }

    public void getAllSubtasksByEpicId() {


    }

}
