package task_version_1_0;

import java.util.ArrayList;

public class Epic extends Task{

    ArrayList<Subtask> subtasks;

    public Epic(String name, String description, int id, ArrayList<Subtask> subtasks) {
        super(name, description, id);
        this.subtasks = subtasks;
    }
}
