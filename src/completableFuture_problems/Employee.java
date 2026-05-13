package completableFuture_problems;

import java.time.LocalDate;

public class Employee {

    private int id;
    private String name;
    private String email;
    private boolean newlyJoined;
    private boolean trainingCompleted;

    public Employee(int id, String name, String email, boolean newlyJoined, boolean trainingCompleted) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.newlyJoined = newlyJoined;
        this.trainingCompleted = trainingCompleted;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isNewlyJoined() {
        return newlyJoined;
    }

    public boolean isTrainingCompleted() {
        return trainingCompleted;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNewlyJoined(boolean newlyJoined) {
        this.newlyJoined = newlyJoined;
    }

    public void setTrainingCompleted(boolean trainingCompleted) {
        this.trainingCompleted = trainingCompleted;
    }
}