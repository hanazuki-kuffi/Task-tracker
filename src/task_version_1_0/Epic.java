package task_version_1_0;

import java.util.ArrayList;

public class Epic extends Task{

    ArrayList<Subtask> list;

    public Epic(String name, String description, int id, ArrayList<Subtask> list) {
        super(name, description, id);
        this.list = list;
    }
}
