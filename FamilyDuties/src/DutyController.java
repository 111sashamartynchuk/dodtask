import java.util.ArrayList;
import java.util.List;

class DutyController {
    private final List<Task> tasks = new ArrayList<>();
    private final List<FamilyMember> members = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void addMember(FamilyMember member) {
        members.add(member);
    }

    public void assignDuties() {
        for (Task task : tasks) {
            members.stream()
                    .filter(m -> m.canHandle(task))
                    .findFirst()
                    .ifPresent(m -> m.addTask(task));
        }
    }
    public List<FamilyMember> getMembers() {
        return members;
    }
}