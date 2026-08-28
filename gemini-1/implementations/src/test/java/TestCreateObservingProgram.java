package gemini;

import gemini.model.AbstractObservingProgramConfigs;
import gemini.model.AbstractSciencePlan;
import gemini.model.AbstractTelePositionPair;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class TestCreateObservingProgram {
    public static void main(String[] args) {

        OCS ocs = new OCS();

        ocs.selectMenu();

        ScienceObserver so = new ScienceObserver();

        for (int i = 1; i <= 5; i++) {
            SciencePlan sp = new SciencePlan();
            sp.setPlanNo(100 + i);
            sp.setName("Science Plan #" + (100 + i));
            sp.setTelescope(SciencePlan.TelescopeLocation.CHILE);

            if (i <= 3) {
                sp.setStatus(AbstractSciencePlan.STATUS.VALIDATED);
            } else {
                sp.setStatus(AbstractSciencePlan.STATUS.SAVED);
            }

            ocs.addSciencePlanForTest(sp);
        }

        System.out.println("===== LIST OF VALIDATED SCIENCE PLANS =====");

        List<SciencePlan> validatedList = new ArrayList<>();   // ✅ ใช้ลิสต์เก็บเฉพาะ VALIDATED
        int index = 0;

        for (SciencePlan sp : ocs.getAllSciencePlans()) {      // ✅ loop จาก plans ทั้งหมด
            if (sp.getStatus() == AbstractSciencePlan.STATUS.VALIDATED) {
                validatedList.add(sp);                         // ✅ เก็บเข้า validatedList
                index++;
                System.out.println(index + ". PlanNo=" + sp.getPlanNo()
                        + ", Name=" + sp.getName()
                        + ", Status=" + sp.getStatus());
            }
        }

        if (validatedList.isEmpty()) {                         // ✅ เช็คว่าไม่มี VALIDATED เลย
            System.out.println("No validated science plans found.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        SciencePlan selectedPlan = null;

        while (selectedPlan == null) {
            System.out.print("\nEnter the number (1-" + validatedList.size()
                    + ") of the VALIDATED science plan you want to use: ");

            int choice = scanner.nextInt();

            if (choice >= 1 && choice <= validatedList.size()) {
                selectedPlan = validatedList.get(choice - 1);
            } else {
                System.out.println("Invalid selection. Please enter a number between 1 and "
                        + validatedList.size() + ".");
            }
        }

        System.out.println("\nSelected science plan: " + selectedPlan.getPlanNo() + "\n");

        ObservingProgram opInput = new ObservingProgram();

        opInput.setScienceObserver(so);
        opInput.setOpticsPrimary("GNZ");

        opInput.setFStop(2.5);
        opInput.setOpticsSecondaryRMS(10.0);
        opInput.setScienceFoldMirrorDegree(35.0);
        opInput.setFoldMirrorType(AbstractObservingProgramConfigs.FoldMirrorType.REFLECTIVE_CONVERGING_BEAM);
        opInput.setModuleContent(2);
        opInput.setCalibrationUnit(AbstractObservingProgramConfigs.CalibrationUnit.Argon);
        opInput.setLightType(AbstractObservingProgramConfigs.LightType.MaunaKeaSkyEmission);
        opInput.setScienceObserver(so);
        so.setFirstName("Been");
        so.setLastName("Popi");

        AbstractTelePositionPair[] telePairs = new AbstractTelePositionPair[1];
        telePairs[0] = new AbstractTelePositionPair(12.0, 40.5) {};
        opInput.setTelePositionPair(telePairs);

        ObservingProgram op = ocs.createObservingProgram(
                selectedPlan,
                opInput.getOpticsPrimary(),
                opInput.getFStop(),
                opInput.getOpticsSecondaryRMS(),
                opInput.getScienceFoldMirrorDegree(),
                opInput.getFoldMirrorType(),
                opInput.getModuleContent(),
                opInput.getCalibrationUnit(),
                opInput.getLightType(),
                opInput.getTelePositionPair(),
                so
        );

        if (op == null) {
            System.out.println("Failed to create Observing Program.");
        } else {
            System.out.println("Observing Program created successfully!");
            System.out.println("---------------------------------------");
            System.out.println("Science Plan : " + op.getSciencePlan().getName());
            System.out.println("Observer     : " + op.getScienceObserver());
            System.out.println("Optics       : " + op.getOpticsPrimary());
            System.out.println("F-Stop       : " + op.getFStop());
            System.out.println("RMS          : " + op.getOpticsSecondaryRMS());
            System.out.println("Mirror Deg   : " + op.getScienceFoldMirrorDegree());
            System.out.println("Fold Type    : " + op.getFoldMirrorType());
            System.out.println("Module       : " + op.getModuleContent());
            System.out.println("Calibration  : " + op.getCalibrationUnit());
            System.out.println("Light Type   : " + op.getLightType());
            System.out.println("Tele Pair    : (" + telePairs[0].getDirection()
                    + ", " + telePairs[0].getDegree() + ")");
        }
    }
}
