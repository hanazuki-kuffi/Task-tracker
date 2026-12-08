package task_version_1_0;

public class Task {

    private int id;
    private String name;
    private String description;
    private Status status;

    public Task(int id, String name, String description) {

        this.name = name;
        this.description = description;
        this.status = Status.NEW;
    }

    public int getId() {
        return id;
    }

    public String getName() {

        return name;
    }
    public String getDescription() {

        return description;
    }

    public Status getStatus() {

        return status;
    }

}
