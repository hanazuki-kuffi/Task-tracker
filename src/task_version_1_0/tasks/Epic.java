package task_version_1_0.tasks;

import java.util.ArrayList;

public class Epic extends Task {

    private ArrayList<Integer> subtasks;

    public Epic(String name, String description, ArrayList<Integer> subtasks) {
        super(name, description);
        this.subtasks = subtasks;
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

}
