package task_version_1_0;

import java.util.ArrayList;
import java.util.HashMap;

public class TaskManager {

    private  int uniqueId = 1;

    private HashMap<Integer, Task> tasks;
    private HashMap<Integer, Subtask> subtasks;
    private HashMap<Integer, Epic> epics;

    public TaskManager(HashMap<Integer, Task> tasks, HashMap<Integer, Subtask> subtasks, HashMap<Integer, Epic> epics) {
        this.tasks = tasks;
        this.subtasks = subtasks;
        this.epics = epics;
    }

    public int getUniqueId() {
        return uniqueId++;
    }

    public void createTask(int id, Task task) {

         id = getUniqueId();
         tasks.put(id, task);
         task.setId(id);
    }

    public void createEpic(int id, Epic epic) {

        id = getUniqueId();
        epics.put(id, epic);
        epic.setId(id);
    }

    public void createSubtask(int id, Subtask subtask) {

        id = getUniqueId();
        subtasks.put(id, subtask);
        subtask.setId(id);

        Epic epic = subtask.getEpic();
        epic.addS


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

    public void getSubtaskByIdk(int id) {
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
    public void getAllSubtasksByEpicId() {

    }

}
