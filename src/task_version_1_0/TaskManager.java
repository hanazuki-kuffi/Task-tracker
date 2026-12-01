package task_version_1_0;

import java.util.ArrayList;
import java.util.HashMap;

public class TaskManager {

    private static Integer uniqueId = 1;

    HashMap<Integer, Task> tasks = new HashMap<>();
    HashMap<Integer, Subtask> subtasks = new HashMap<>();
    HashMap<Integer, Epic> epics = new HashMap<>();


    public void update(Task task) {
        tasks.put(task.getId(), task);
        subtasks.put(task.getId(), (Subtask) task);
        epics.put(task.getId(), (Epic) task);

    }

//    public ArrayList<Task> getAllTasks() { // это будет list
//        Task task = new Task("csjkcn", " dccds", 4);
//        ArrayList<TaskManager> listTasks = new ArrayList();
//        listTasks.add(task);
//
//         return listTasks.add(getTask(), getSubtasks(), getEpic());

//    }

    public ArrayList<Task> getTasks() {
        ArrayList<Task> listTasks = new ArrayList<>();

        for (Task task : tasks.values()) {
            listTasks.add(task);
        }

        return listTasks;
    }

    public ArrayList<Subtask> getSubtasks() {

        ArrayList<Subtask> listSubtasks = new ArrayList<>();

        for(Subtask subtask : subtasks.values()) {
            listSubtasks.add(subtask);
        }
        return listSubtasks;
    }

    public ArrayList<Epic> getEpics() {

        ArrayList<Epic> listEpics = new ArrayList<>();

        for (Epic epic : epics.values()) {
            listEpics.add(epic);
        }
        return listEpics;
    }


    public void delete() {

    }

    public static Integer getById() {
       return uniqueId++;
    }

    public void createTask(Task task) {

    }

    public void createSubtask(Subtask subtask) {

    }

    public void createEpic(Epic epic) {

    }

    public void deleteById() {

    }

    public void getAllSubtasksByEpicId() {

    }

}
