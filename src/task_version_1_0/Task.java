package task_version_1_0;

public class Task {

    private int id;
    private String name;
    private String description;
    private Status status;

    public Task(String name, String description) {

        this.name = name;
        this.description = description;
        this.status = Status.NEW;
    }

    public int getId() {

        return id;
    }

    public void setId(int id) {
        if (this.id == 0) {
            this.id = id;
        }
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
