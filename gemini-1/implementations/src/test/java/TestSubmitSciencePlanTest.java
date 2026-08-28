package gemini;

import gemini.model.AbstractSciencePlan;
import gemini.model.AbstractTelePositionPair;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestSubmitSciencePlanTest {
    public static void main(String[] args) {
        OCS ocs = new OCS();
        ocs.selectMenu();

        Scanner scanner = new Scanner(System.in);

        Astronomer as = new Astronomer();
        as.setId(1);
        as.setFirstName("Chaiyong");
        as.setLastName("Ragkhitwetsagul");
        as.setInstitution("Mahidol University");

        List<SciencePlan> plans = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            SciencePlan sp = new SciencePlan();
            sp.setPlanNo(100 + i);
            sp.setName("Science Plan #" + (100 + i));

            if (i <= 3) {
                sp.setStatus(AbstractSciencePlan.STATUS.SAVED);      // URS: created
            } else if (i <= 6) {
                sp.setStatus(AbstractSciencePlan.STATUS.TESTED);     // พร้อม submit
            } else if (i <= 8) {
                sp.setStatus(AbstractSciencePlan.STATUS.SUBMITTED);  // เคย submit แล้ว
            } else if (i == 9) {
                sp.setStatus(AbstractSciencePlan.STATUS.RUNNING);    // URS: executed
            } else {
                sp.setStatus(AbstractSciencePlan.STATUS.INVALIDATED); // ถูก invalid
            }

            plans.add(sp);

            ocs.addSciencePlanForTest(sp);
        }

        while (true) {

            // 1) แสดง science plans ทั้งหมดก่อน (ตาม URS ข้อ 2)
            System.out.println("===== All Science Plans (no filter) =====");
            for (int i = 0; i < plans.size(); i++) {
                SciencePlan sp = plans.get(i);
                System.out.println((i + 1) + ". PlanNo=" + sp.getPlanNo()
                        + ", Name=" + sp.getName()
                        + ", Status=" + sp.getStatus());
            }
            System.out.println("=========================================\n");

            System.out.println("----- Filter Science Plans by Status -----");
            System.out.println("0. No filter (show all)");
            System.out.println("1. created   (SAVED)");
            System.out.println("2. tested    (TESTED)");
            System.out.println("3. submitted (SUBMITTED)");
            System.out.println("4. validated (VALIDATED)");
            System.out.println("5. executed  (RUNNING)");
            System.out.println("9. Exit");
            System.out.print("Select filter (0-5, 9 to exit): ");

            int filterChoice;
            try {
                filterChoice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Show all statuses.\n");
                filterChoice = 0;
            }

            if (filterChoice == 9) {
                System.out.println("Exit test.");
                break;
            }

            List<SciencePlan> displayList = new ArrayList<>();
            for (SciencePlan sp : plans) {
                AbstractSciencePlan.STATUS st = sp.getStatus();

                if (filterChoice == 0) {
                    displayList.add(sp);
                } else if (filterChoice == 1 && st == AbstractSciencePlan.STATUS.SAVED) {
                    displayList.add(sp);          // URS: created
                } else if (filterChoice == 2 && st == AbstractSciencePlan.STATUS.TESTED) {
                    displayList.add(sp);          // tested
                } else if (filterChoice == 3 && st == AbstractSciencePlan.STATUS.SUBMITTED) {
                    displayList.add(sp);          // submitted
                } else if (filterChoice == 4 && st == AbstractSciencePlan.STATUS.VALIDATED) {
                    displayList.add(sp);          // validated
                } else if (filterChoice == 5 && st == AbstractSciencePlan.STATUS.RUNNING) {
                    displayList.add(sp);          // URS: executed
                }
            }

            System.out.println("\n===== Science Plans List (after filter) =====");
            if (displayList.isEmpty()) {
                System.out.println("No science plans found for this status.\n");
                continue;   // กลับไปแสดงทั้งหมด + เลือก filter ใหม่
            }

            for (int i = 0; i < displayList.size(); i++) {
                SciencePlan sp = displayList.get(i);
                System.out.println((i + 1) + ". PlanNo=" + sp.getPlanNo()
                        + ", Name=" + sp.getName()
                        + ", Status=" + sp.getStatus());
            }
            System.out.println("0. Back (select filter again)");
            System.out.print("Select a science plan to submit (0-" + displayList.size() + "): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.\n");
                continue;
            }

            if (choice == 0) {
                System.out.println();
                continue;
            }

            if (choice < 1 || choice > displayList.size()) {
                System.out.println("Invalid choice. Please try again.\n");
                continue;
            }

            SciencePlan selected = displayList.get(choice - 1);
            System.out.println("\n--- You selected PlanNo " + selected.getPlanNo()
                    + " (Status=" + selected.getStatus() + ") ---");

            if (selected.getStatus() == AbstractSciencePlan.STATUS.TESTED) {
                // ✅ เฉพาะแผนที่ TESTED แล้วเท่านั้น ถึงจะถามยืนยัน
                System.out.println("The system asks for confirmation of the science plan submission.");
                System.out.println("1. Confirm");
                System.out.println("2. Cancel");
                System.out.print("Select (1-2): ");

                String confirmInput = scanner.nextLine().trim();
                if (!confirmInput.equals("1")) {
                    // 4.2 If the astronomer selects “Cancel”
                    System.out.println("Submission cancelled. Returning to Science Plans list.\n");
                    continue; // กลับไปเริ่ม loop ใหม่ (step 2)
                }

                String result = ocs.submitSciencePlan(selected, as);
                System.out.println("System message: " + result);
                System.out.println("Status after submission attempt: " + selected.getStatus());
                System.out.println();

            } else {
                // ไม่ต้องถามคอนเฟิร์ม → ให้ submit ตรง แล้วให้ OCS บอกเหตุผลว่า submit ไม่ได้
                String result = ocs.submitSciencePlan(selected, as);
                System.out.println("System message: " + result);
                System.out.println("Status after submission attempt: " + selected.getStatus());
                System.out.println();
            }
        }

        scanner.close();
    }
}
