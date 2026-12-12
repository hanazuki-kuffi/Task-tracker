package task_version_1_0;

import java.util.ArrayList;

public class Epic extends Task{

    private ArrayList<Subtask> subtasks;

    public Epic(String name, String description, ArrayList<Subtask> subtasks) {
        super(name, description);
        this.subtasks = subtasks;
    }

    public ArrayList<Subtask> getSubtasks() {
        return subtasks;
    }

   public void addSubtask(Subtask subtask) {
        subtasks.add(subtask);
   }

}
