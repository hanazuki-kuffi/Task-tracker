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


    public Map<Integer, Task> getTasks() {

        return tasks;
    }

    public Map<Integer, Subtask> getSubtask() {

        return subtasks;
    }

    public Map<Integer, Epic> getEpics() {

        return epics;
    }

    public void setTasks(HashMap<Integer, Task> tasks) {

        this.tasks = tasks;
    }

    public void setSubtasks(HashMap<Integer, Subtask> subtasks) {

        this.subtasks = subtasks;
    }

    public void setEpics(HashMap<Integer, Epic> epics) {

        this.epics = epics;
    }

    public TaskManager(HashMap<Integer, Task> tasks, HashMap<Integer, Subtask> subtasks, HashMap<Integer, Epic> epics) {
        this.tasks = tasks;
        this.subtasks = subtasks;
        this.epics = epics;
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
        Epic epic = subtask.getEpic(); // что бы сабтаск епикка киру ушиин эффективнее будет когда епикка сабтаскты присвайвание жасаган
        epic.addSubtask(subtask.getId()); // изначально сабтаск и эпик бир бирине связано болганы ущин через его методов получаем и присвайваем значение
//        Epic = add subtask;
//        Subtask = getEpic;
    }



    public void updateTask(int id, Task newTask) {

        tasks.replace(id, tasks.get(id), newTask);
    }

    public void updateSubtask(int id, Subtask newSubtask) {

        subtasks.replace(id, subtasks.get(id), newSubtask);
    }

    public void updateEpic(int id, Epic newEpic) {

        epics.replace(id,epics.get(id), newEpic);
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

    public void getTaskById(int id) {
        if (tasks.containsKey(id)) {
            tasks.get(id);
        }
    }

    public void getSubtaskById(int id) {
        if (subtasks.containsKey(id)) {
            subtasks.get(id);
        }
    }

    public void getEpicById(int id) {
        if (epics.containsKey(id)) {
            epics.get(id);
        }
    }


    public void deleteById(int id) {

        if (tasks.containsKey(id)) {
            tasks.remove(id);
            return;
        }

        if (epics.containsKey(id)) {
            epics.remove(id);
            return;
        }

        if (subtasks.containsKey(id)) {
            subtasks.remove(id);
            return;
        }

    }
    public ArrayList<Integer> getAllSubtasksByEpicId(int id) {
        Epic epic = epics.get(id);
        return epic.getSubtasks();
    }

}
