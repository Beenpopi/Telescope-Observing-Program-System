package com.example.implementation;

import gemini.*;
import gemini.model.*;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@RestController
@RequestMapping("/api")
public class GeminiController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("/createSciencePlan")
    public String createSciencePlan() {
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

        sp2.setContrast(100.0);
        sp2.setExposure(1.0);
        sp2.setHighlights(0.0);
        sp2.setShadows(0.0);
        sp2.setBlacks(0.0);
        sp2.setWhites(0.0);

        String r2 = ocs.createSciencePlan(sp2, as);


        return "First create: " + r1 + "\nSecond create: " + r2;
    }



    @GetMapping("/submitSciencePlan")
    public String submitSciencePlan(@RequestParam(defaultValue = "0") int filter,
                                    @RequestParam(defaultValue = "0") int submit) {
        StringBuilder sb = new StringBuilder();
        sb.append("<pre>");

        OCS ocs = new OCS();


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

            if      (i <= 3) sp.setStatus(AbstractSciencePlan.STATUS.SAVED);
            else if (i <= 6) sp.setStatus(AbstractSciencePlan.STATUS.TESTED);
            else if (i <= 8) sp.setStatus(AbstractSciencePlan.STATUS.SUBMITTED);
            else if (i == 9) sp.setStatus(AbstractSciencePlan.STATUS.RUNNING);
            else             sp.setStatus(AbstractSciencePlan.STATUS.INVALIDATED);

            plans.add(sp);
            ocs.addSciencePlanForTest(sp);
        }

        sb.append("===== All Science Plans (no filter) =====\n");
        for (int i = 0; i < plans.size(); i++) {
            SciencePlan sp = plans.get(i);
            sb.append((i + 1) + ". PlanNo=" + sp.getPlanNo()
                    + ", Name=" + sp.getName()
                    + ", Status=" + sp.getStatus() + "\n");
        }
        sb.append("=========================================\n\n");

        sb.append("----- Filter Science Plans by Status -----\n");
        sb.append("To select a filter, use URL parameter ?filter=NUMBER\n");
        sb.append("Example: /api/submitSciencePlan?filter=2\n\n");
        sb.append("0. No filter (show all)\n");
        sb.append("1. created   (SAVED)\n");
        sb.append("2. tested    (TESTED)\n");
        sb.append("3. submitted (SUBMITTED)\n");
        sb.append("4. validated (VALIDATED)\n");
        sb.append("5. executed  (RUNNING)\n");
        sb.append("9. Exit\n");
        sb.append("Select filter: ").append(filter).append("\n\n");

        List<SciencePlan> displayList = new ArrayList<>();
        for (SciencePlan sp : plans) {
            AbstractSciencePlan.STATUS st = sp.getStatus();
            if (filter == 0) displayList.add(sp);
            else if (filter == 1 && st == AbstractSciencePlan.STATUS.SAVED) displayList.add(sp);
            else if (filter == 2 && st == AbstractSciencePlan.STATUS.TESTED) displayList.add(sp);
            else if (filter == 3 && st == AbstractSciencePlan.STATUS.SUBMITTED) displayList.add(sp);
            else if (filter == 4 && st == AbstractSciencePlan.STATUS.VALIDATED) displayList.add(sp);
            else if (filter == 5 && st == AbstractSciencePlan.STATUS.RUNNING) displayList.add(sp);
        }

        sb.append("===== Science Plans List (after filter) =====\n");
        for (SciencePlan sp : displayList) {
            sb.append("PlanNo=" + sp.getPlanNo()
                    + ", Name=" + sp.getName()
                    + ", Status=" + sp.getStatus() + "\n");
        }
        sb.append("\n");

        sb.append("----- How to Submit a Science Plan -----\n");
        sb.append("Use URL parameter: ?submit=PLAN_NO\n");
        sb.append("Example: /api/submitSciencePlan?submit=104\n");
        sb.append("You can combine filter + submit:\n");
        sb.append("Example: /api/submitSciencePlan?filter=2&submit=104\n\n");

        if (submit != 0) {
            SciencePlan target = plans.stream()
                    .filter(p -> p.getPlanNo() == submit)
                    .findFirst()
                    .orElse(null);

            sb.append("----- Submit Result -----\n");

            if (target == null) {
                sb.append("PlanNo ").append(submit).append(" not found.\n");
            } else {
                String result = ocs.submitSciencePlan(target, as);
                sb.append("System message: ").append(result).append("\n");
                sb.append("New status: ").append(target.getStatus()).append("\n");
            }
            sb.append("\n");
        }

        sb.append("</pre>");
        return sb.toString();
    }

    @GetMapping("/createObservingProgram")
    public String createObservingProgram(@RequestParam(defaultValue = "0") int select) {
        StringBuilder sb = new StringBuilder();
        sb.append("<pre>");

        OCS ocs = new OCS();


        // create ScienceObserver
        ScienceObserver so = new ScienceObserver();
        so.setFirstName("Been");
        so.setLastName("Popi");

        // create 5 science plans
        for (int i = 1; i <= 5; i++) {
            SciencePlan sp = new SciencePlan();
            sp.setPlanNo(100 + i);
            sp.setName("Science Plan #" + (100 + i));
            sp.setTelescope(SciencePlan.TelescopeLocation.CHILE);

            if (i <= 3) sp.setStatus(AbstractSciencePlan.STATUS.VALIDATED);
            else        sp.setStatus(AbstractSciencePlan.STATUS.SAVED);

            ocs.addSciencePlanForTest(sp);
        }

        sb.append("===== LIST OF VALIDATED SCIENCE PLANS =====\n");

        List<SciencePlan> validatedList = new ArrayList<>();
        int index = 0;

        for (SciencePlan sp : ocs.getAllSciencePlans()) {
            if (sp.getStatus() == AbstractSciencePlan.STATUS.VALIDATED) {
                validatedList.add(sp);
                index++;
                sb.append(index + ". PlanNo=" + sp.getPlanNo()
                        + ", Name=" + sp.getName()
                        + ", Status=" + sp.getStatus() + "\n");
            }
        }

        if (validatedList.isEmpty()) {
            sb.append("No validated science plans found.\n</pre>");
            return sb.toString();
        }

        sb.append("\nSelect a plan using ?select=NUMBER\n");
        sb.append("Your choice: ").append(select).append("\n\n");

        if (select < 1 || select > validatedList.size()) {
            sb.append("No plan selected or invalid selection.\n</pre>");
            return sb.toString();
        }

        SciencePlan selectedPlan = validatedList.get(select - 1);
        sb.append("Selected science plan: ").append(selectedPlan.getPlanNo()).append("\n\n");

        // Create OP input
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

        AbstractTelePositionPair[] telePairs = new AbstractTelePositionPair[1];
        telePairs[0] = new AbstractTelePositionPair(12.0, 40.5) {};
        opInput.setTelePositionPair(telePairs);

        // Create OP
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
            sb.append("Failed to create Observing Program.\n</pre>");
            return sb.toString();
        }

        sb.append("Observing Program created successfully!\n");
        sb.append("---------------------------------------\n");
        sb.append("Science Plan : ").append(op.getSciencePlan().getName()).append("\n");
        sb.append("Observer     : ").append(op.getScienceObserver()).append("\n");
        sb.append("Optics       : ").append(op.getOpticsPrimary()).append("\n");
        sb.append("F-Stop       : ").append(op.getFStop()).append("\n");
        sb.append("RMS          : ").append(op.getOpticsSecondaryRMS()).append("\n");
        sb.append("Mirror Deg   : ").append(op.getScienceFoldMirrorDegree()).append("\n");
        sb.append("Fold Type    : ").append(op.getFoldMirrorType()).append("\n");
        sb.append("Module       : ").append(op.getModuleContent()).append("\n");
        sb.append("Calibration  : ").append(op.getCalibrationUnit()).append("\n");
        sb.append("Light Type   : ").append(op.getLightType()).append("\n");
        sb.append("Tele Pair    : (").append(telePairs[0].getDirection())
                .append(", ").append(telePairs[0].getDegree()).append(")\n");

        sb.append("</pre>");
        return sb.toString();
    }

    @GetMapping("/updateStatus")
    public String updateStatus(@RequestParam(name = "planNo", required = false) Integer planNo) {
        StringBuilder sb = new StringBuilder();
        sb.append("<pre>");

        OCS ocs = new OCS();

        List<SciencePlan> plans = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            SciencePlan sp = new SciencePlan();
            sp.setPlanNo(100 + i);
            sp.setName("Science Plan #" + (100 + i));
            sp.setStatus(AbstractSciencePlan.STATUS.SAVED);

            plans.add(sp);
            ocs.addSciencePlanForTest(sp);
        }

        sb.append("===== Science Plans Before Testing =====\n");
        for (SciencePlan sp : plans) {
            sb.append("PlanNo=")
                    .append(sp.getPlanNo())
                    .append(", Name=")
                    .append(sp.getName())
                    .append(", Status=")
                    .append(sp.getStatus())
                    .append("\n");
        }
        sb.append("========================================\n\n");

        if (planNo == null) {
            sb.append("Please select a plan using ?planNo=PLAN_NUMBER\n");
            sb.append("Example: /api/updateStatus?planNo=101\n");
            sb.append("</pre>");
            return sb.toString();
        }

        sb.append("Your selected PlanNo: ").append(planNo).append("\n");

        SciencePlan selected = ocs.getSciencePlanByNo(planNo);
        if (selected == null) {
            sb.append("Science plan ").append(planNo).append(" not found.\n</pre>");
            return sb.toString();
        }

        String msg = ocs.testSciencePlan(selected);

        sb.append("System message: ").append(msg).append("\n");
        sb.append("Current status: ").append(selected.getStatus()).append("\n");
        sb.append("</pre>");

        return sb.toString();
    }



}

