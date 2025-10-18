import java.util.*;

public class FamilyDuties {
    public static void main(String[] args) {
        DutyController controller = new DutyController();
        controller.addTask(new Cleaning());
        controller.addTask(new Cooking());
        controller.addTask(new KidsEducation());

        controller.addMember(new Mother("Anna"));
        controller.addMember(new Father("John"));
        controller.addMember(new IndependentChild("Mike"));

        controller.assignDuties();
        controller.getMembers().forEach(FamilyMember::performTasks);
    }
}