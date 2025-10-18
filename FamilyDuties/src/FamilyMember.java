import java.util.*;

abstract class FamilyMember {
    protected String name;
    protected List<Task> tasks = new ArrayList<>();

    public FamilyMember(String name) {
        this.name = name;
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void performTasks() {
        System.out.println(name + " performing:");
        tasks.forEach(Task::perform);
    }

    public boolean canHandle(Task task) {
        return false;
    }
}
