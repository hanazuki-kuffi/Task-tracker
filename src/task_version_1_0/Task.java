package task_version_1_0;

public class Task {

    private String name;
    private String description;
    private int id;
    private Status status;

    public Task(String name, String description, int id) {
        this.name = name;
        this.description = description;
        this.id = id;
        this.status = Status.NEW;
    }


    public String getName() {

        return name;
    }
    public String getDescription() {

        return description;
    }

    public int getId() {

        return id;
    }

    public Status getStatus() {

        return status;
    }

}
