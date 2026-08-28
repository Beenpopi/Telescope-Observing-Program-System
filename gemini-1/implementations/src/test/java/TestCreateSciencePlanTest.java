package gemini;

import gemini.model.AbstractSciencePlan;
import gemini.model.AbstractTelePositionPair;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestCreateSciencePlanTest {
    public static void main(String[] args) {
        OCS ocs = new OCS();
        ocs.selectMenu();

        Astronomer as = new Astronomer();
        as.setId(1);
        as.setInstitution("Mahidol University");
        as.setFirstName("Chaiyong");
        as.setLastName("Ragkhitwetsagul");


        SciencePlan sp3 = new SciencePlan();
        sp3.setName("Galaxy Observation Plan");
        sp3.setFunding(10000.50);
        sp3.setObjective("Observe galaxy clusters for dark matter distribution analysis.");
        sp3.setStartDate(LocalDate.of(2025, 2, 1));
        sp3.setEndDate(LocalDate.of(2025, 2, 5));
        sp3.setTelescope(SciencePlan.TelescopeLocation.CHILE);
        sp3.setTarget("Gemini");

        sp3.setFileType(SciencePlan.FileType.RAW);
        sp3.setFileQuality(SciencePlan.FileQuality.FINE);
        sp3.setColorType(SciencePlan.ColorType.BW_MODE);

        sp3.setContrast(1.2);
        sp3.setExposure(0.8);
        sp3.setHighlights(0.1);
        sp3.setShadows(0.2);
        sp3.setBlacks(0.5);
        sp3.setWhites(0.1);

        String r1 = ocs.createSciencePlan(sp3, as);
        System.out.println("First create : " + r1);


        ocs.selectMenu();

        SciencePlan sp2 = new SciencePlan();
        sp2.setName("Galaxyyyyyyyy Observation Plan"); // 🔁 ชื่อเหมือน sp1
        sp2.setFunding(9000.00);
        sp2.setObjective("Another objective");
        sp2.setStartDate(LocalDate.of(2025, 2, 1));
        sp2.setEndDate(LocalDate.of(2025, 2, 5));
        sp2.setTelescope(SciencePlan.TelescopeLocation.HAWAII);
        sp2.setTarget("Gemini");

        sp2.setFileType(SciencePlan.FileType.RAW);
        sp2.setFileQuality(SciencePlan.FileQuality.FINE);
        sp2.setColorType(SciencePlan.ColorType.BW_MODE);

        sp2.setContrast(-101.0);
        sp2.setExposure(1.0);
        sp2.setHighlights(0.0);
        sp2.setShadows(0.0);
        sp2.setBlacks(0.0);
        sp2.setWhites(0.0);

        String r2 = ocs.createSciencePlan(sp2, as);
        System.out.println("Second create: " + r2);
        printAllPlans(ocs);
    }

    private static void printAllPlans(OCS ocs) {
        System.out.println("=== NORMAL PLANS ===");
        int i = 1;
        for (SciencePlan p : ocs.getAllSciencePlans()) {
            System.out.println(i++ + ". " + p.getName());
        }

        System.out.println("=== DRAFT PLANS ===");
        i = 1;
        for (SciencePlan p : ocs.getAllDraftSciencePlans()) {
            System.out.println(i++ + ". " + p.getName());
        }
    }

}



