package task_version_1_0;

public class Subtask extends Task {

    Epic epic;

    public Subtask(String name, String description, int id, Epic epic) {
        super(name, description, id);
        this.epic = epic;
    }
}
