package task_version_1_0.manager;

import task_version_1_0.tasks.Epic;
import task_version_1_0.tasks.Subtask;
import task_version_1_0.tasks.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TaskManager {

    private  int uniqueId = 1;

    private HashMap<Integer, Task> tasks;
    private HashMap<Integer, Subtask> subtasks;
    private HashMap<Integer, Epic> epics;

    public TaskManager() {
        this.tasks = new HashMap<>();
        this.subtasks = new HashMap<>();
        this.epics = new HashMap<>();
    }

    public void createTask(Task task) {
        task.setId(uniqueId); // мынаны объектке ставим      Task task = new Task(): id
        tasks.put(uniqueId++, task); // мынаны хэшка ставим    task(key: id, value: name, description, status.NEW)

    }

    public void createEpic(Epic epic) {
        epic.setId(uniqueId);      //  Epic epic = new Epic(): id
        epics.put(uniqueId++, epic);  // epic(key: id, value: name, description, status.NEW, list Integer [id subtask])
    }

    public void createSubtask(Subtask subtask) {

        subtask.setId(uniqueId); // Subtask subtask = new Subtask(): id
        subtasks.put(uniqueId++, subtask); // subtask(key: id value: name, description, status.NEW, obj epic)
                                             // goal: subtask-ты epic-ке тыгу калай?
//        Epic epic = subtask.getEpic(); // что бы сабтаск епикка киру ушиин эффективнее будет когда епикка сабтаскты присвайвание жасаган
//        epic.addSubtask(subtask.getId()); // изначально сабтаск и эпик бир бирине связано болганы ущин через его методов получаем и присвайваем значение
//        Epic = add subtask;
//        Subtask = getEpic;
    }



    public void updateTask(Task newTask) {

    }

    public void updateSubtask(Subtask newSubtask) {

    }

    public void updateEpic(Epic newEpic) {


    }
    private void updateEpicStatus(int epicId) {

    }

    public ArrayList<Task> getListTasks() {
        ArrayList<Task> listTasks = new ArrayList<>();

        for (Task task : tasks.values()) {
            listTasks.add(task);
        }
        return listTasks;
    }

    public ArrayList<Subtask> getListSubtasks() {

        ArrayList<Subtask> listSubtasks = new ArrayList<>();

        for(Subtask subtask : subtasks.values()) {
            listSubtasks.add(subtask);
        }
        return listSubtasks;
    }

    public ArrayList<Epic> getListEpics() {

        ArrayList<Epic> listEpics = new ArrayList<>();

        for (Epic epic : epics.values()) {
            listEpics.add(epic);
        }
        return listEpics;
    }


    public void deleteAllTasks() {
        tasks.clear();
        subtasks.clear();
        epics.clear();
    }

    public int getTaskById(int id) {
        if (tasks.containsKey(id)) {
            tasks.get(id);
        }
        return id;
    }

    public int getSubtaskById(int id) {
        if (subtasks.containsKey(id)) {
            subtasks.get(id);
        }
        return id;
    }

    public int getEpicById(int id) {
        if (epics.containsKey(id)) {
            epics.get(id);
        }
        return id;
    }

    public void deleteTaskById(int id) {

        tasks.get(id);
        tasks.remove(id);
    }

    public void deleteSubtaskById(int id) {

        subtasks.get(id);
        subtasks.remove(id);
    }

    public void deleteEpicById(int id) {

        epics.get(id);
        epics.remove(id);
    }


    public ArrayList<Integer> getAllSubtasksByEpicId(int id) {
        Epic epic = epics.get(id);
        return epic.getSubtasks();
    }
}