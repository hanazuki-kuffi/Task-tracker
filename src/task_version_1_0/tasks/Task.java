package task_version_1_0.tasks;

import task_version_1_0.status.Status;

public class Task {

    private int id;
    private String name;
    private String description;
    protected Status status; // был доступным в классе наследника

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

    public void setStatus(Status status) {
        this.status = status;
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
