package simao.todolist.entity.enums;

public enum StatusTask {
    TODO("todo"),
    IN_PROGRESS("in-progress"),
    DONE("done");

    private String value;

    StatusTask(String value) {
        this.value = value;
    }

    public static StatusTask fromString(String status) {
       return switch (status) {
            case "in_progress" -> StatusTask.IN_PROGRESS;
            case "done" -> StatusTask.DONE;
            default -> StatusTask.TODO;
        };
    }

    public String getValue() {
        return value;
    }
}
