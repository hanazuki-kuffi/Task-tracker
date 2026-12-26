package task_version_1_0.tasks;

import task_version_1_0.status.Status;

import java.util.ArrayList;

public class Epic extends Task {

    private ArrayList<Integer> subtasks;


    public Epic(String name, String description) {
        super(name, description);
        this.subtasks = new ArrayList<>();
    }

    public Epic(String name, String description, ArrayList<Integer> subtasks) {
        super(name, description);
        this.subtasks = subtasks;
    }

    public void setStatus(Status status) {

        this.status = status;
    }

    public ArrayList<Integer> getSubtasks() {

        return new ArrayList<>(subtasks);
    }

   public void addSubtask(int id) {

        subtasks.add(id);
   }

   public void deleteSubtasks(int id) {

        subtasks.remove(id);
   }

   public void clearSubtasks() {

        subtasks.clear();
   }

}
