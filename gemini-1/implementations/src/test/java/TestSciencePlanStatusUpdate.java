package gemini;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import gemini.model.AbstractSciencePlan;

public class TestSciencePlanStatusUpdate {

    public static void main(String[] args) {
        OCS ocs = new OCS();
        Scanner scanner = new Scanner(System.in);

        List<SciencePlan> plans = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            SciencePlan sp = new SciencePlan();
            sp.setPlanNo(100 + i);
            sp.setName("Science Plan #" + (100 + i));

            sp.setStatus(AbstractSciencePlan.STATUS.SAVED);

            plans.add(sp);
            ocs.addSciencePlanForTest(sp);   // ให้ OCS รู้จักแผนนี้
        }

        System.out.println("===== Science Plans Before Testing =====");
        for (SciencePlan sp : plans) {
            System.out.println("PlanNo=" + sp.getPlanNo()
                    + ", Name=" + sp.getName()
                    + ", Status=" + sp.getStatus());
        }
        System.out.println("========================================");

        System.out.print("Enter PlanNo to test: ");
        int planNo = Integer.parseInt(scanner.nextLine().trim());

        SciencePlan selected = ocs.getSciencePlanByNo(planNo);
        if (selected == null) {
            System.out.println("Science plan " + planNo + " not found.");
            return;
        }

        String msg = ocs.testSciencePlan(selected);
        System.out.println("System message: " + msg);
        System.out.println("Current status: " + selected.getStatus());

        scanner.close();
    }
}
