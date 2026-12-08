package task_version_1_0;

import java.util.ArrayList;
import java.util.HashMap;

public class TaskManager {

    private static int uniqueId = 0;

    private HashMap<Integer, Task> tasks = new HashMap<>();
    private HashMap<Integer, Subtask> subtasks = new HashMap<>();
    private HashMap<Integer, Epic> epics = new HashMap<>();




    public void updateTask(Task task) {
        tasks.put(task.getId(), task);
    }

    public void updateSubtask(Subtask subtask) {
        subtasks.put(subtask.getId(), subtask);
    }

    public void updateEpic(Epic epic) {
        epics.put(epic.getId(), epic);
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


    public void deleteTask() {

    }

    public void deleteSubtask() {

    }

    public void deleteEpic() {

    }


    public void createTask(Task task) {
        uniqueId++; ///если мы берем у одного и тоже класса несколько экземпляров то id не должен обнуляться

    }

    public void createSubtask(Subtask subtask) {
        uniqueId++;
    }

    public void createEpic(Epic epic) {
        uniqueId++;
    }

    public void deleteById() {

    }

    public void getAllSubtasksByEpicId() {

    }

}
