package gemini;

import gemini.model.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OCS implements GeminiAPI<SciencePlan, ObservingProgram, ObservingProgramConfigs,
        AstronomicalData, Astronomer, ScienceObserver> {

    private final List<AbstractSciencePlan> sciencePlans = new ArrayList<>();
    private final List<ObservingProgram> observingPrograms = new ArrayList<>();
    private final List<AbstractSciencePlan> draftSciencePlans = new ArrayList<>();

    public void addSciencePlanForTest(SciencePlan sp) {
        if (sp != null) {
            sciencePlans.add(sp);
        }
    }

    public void selectMenu() {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.println("========== Gemini OCS Menu ==========");
        System.out.println("1. Create science plan");
        System.out.println("2. Submit science plan");
        System.out.println("3. Create observing program");
        System.out.print("Select menu (1-3): ");

        String choice = sc.nextLine().trim();

        switch (choice) {
            case "1":
                System.out.println("You selected: Create science plan");
                System.out.println("ํYou selected a button to create a new science plan.");
                break;
            case "2":
                System.out.println("You selected: Submit science plan");
                break;
            case "3":
                System.out.println("You selected: Create observing program");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    @Override
    public ArrayList<SciencePlan> getAllSciencePlans() {
        ArrayList<SciencePlan> result = new ArrayList<>();
        for (AbstractSciencePlan sp : sciencePlans) {
            if (sp instanceof SciencePlan) {
                result.add((SciencePlan) sp);
            }
        }
        return result;
    }

    @Override
    public SciencePlan getSciencePlanByNo(int planNo) {
        for (AbstractSciencePlan sp : sciencePlans) {
            if (sp.getPlanNo() == planNo && sp instanceof SciencePlan) {
                return (SciencePlan) sp;
            }
        }
        return null;
    }

    public List<SciencePlan> getAllDraftSciencePlans() {
        List<SciencePlan> result = new ArrayList<>();
        for (AbstractSciencePlan sp : draftSciencePlans) {
            if (sp instanceof SciencePlan) {
                result.add((SciencePlan) sp);
            }
        }
        return result;
    }

    @Override
    public String createSciencePlan(SciencePlan sp, Astronomer an) {
        if (sp == null || an == null) {
            return "Science plan or astronomer is null.";
        }

        String creator = an.getFirstName();
        if (an.getLastName() != null && !an.getLastName().isBlank()) {
            creator += " " + an.getLastName();
        }
        sp.setCreator(creator);

        // check required fields + save draft
        if (sp.getName() == null ||
                sp.getObjective() == null ||
                sp.getStartDate() == null ||
                sp.getEndDate() == null ||
                sp.getTelescope() == null ||
                sp.getTarget() == null) {

            System.out.println("Please complete all required fields before saving the science plan.");
            System.out.print("Do you want to save this science plan as a draft? (Y/N): ");

            java.util.Scanner sc = new java.util.Scanner(System.in);
            String answer = sc.nextLine().trim();

            if (answer.equalsIgnoreCase("Y")) {
                if (sp.getStatus() == null) {
                    sp.setStatus(AbstractSciencePlan.STATUS.SAVED);
                }

                try {
                    draftSciencePlans.add(sp);
                } catch (Exception e) {
                    return "Unable to save the science plan due to network or system error. Please try again later.";
                }

                return "Science plan saved as draft (incomplete). You can resume and complete it later.";
            } else {
                return "Please complete all required fields before saving the science plan.";
            }
        }

        // basic validations
        if (sp.getStartDate().isAfter(sp.getEndDate())) {
            return "Start date cannot be after end date.";
        }

        if (!isCompatibleWithLegacyOCS(sp)) {
            return "Input data is not compatible with the legacy OCS system.";
        }

        if (sp.getFunding() <= 0) {
            return "Funding amount must be a positive numerical value.";
        }

        if (sp.getColorType() == SciencePlan.ColorType.COLOR_MODE) {
            if (sp.getBrightness() == null ||
                    sp.getSaturation() == null ||
                    sp.getLuminance() == null ||
                    sp.getHue() == null) {
                return "Please complete all required fields for the selected data processing mode.";
            }
        } else if (sp.getColorType() == SciencePlan.ColorType.BW_MODE) {
            if (sp.getHighlights() == null ||
                    sp.getShadows() == null ||
                    sp.getWhites() == null ||
                    sp.getBlacks() == null) {
                return "Please complete all required fields for the selected data processing mode.";
            }
        }

        try {
            StarSystem.CONSTELLATIONS.valueOf(sp.getTarget().trim());
        } catch (IllegalArgumentException e) {
            return "Selected target not found in the star catalogue. Please choose a valid target.";
        }

        double min = -100.00;
        double max = 100.0;

        if (sp.getContrast() < min || sp.getContrast() > max ||
                sp.getExposure() < min || sp.getExposure() > max) {
            return "Invalid input value. Please enter valid decimal numbers within the allowed range.";
        }

        if (sp.getColorType() == SciencePlan.ColorType.COLOR_MODE) {
            if (sp.getBrightness() < min || sp.getBrightness() > max ||
                    sp.getSaturation() < min || sp.getSaturation() > max ||
                    sp.getLuminance() < min || sp.getLuminance() > max ||
                    sp.getHue() < min || sp.getHue() > max) {
                return "Invalid input value. Please enter valid decimal numbers within the allowed range.";
            }
        } else if (sp.getColorType() == SciencePlan.ColorType.BW_MODE) {
            if (sp.getHighlights() < min || sp.getHighlights() > max ||
                    sp.getShadows() < min || sp.getShadows() > max ||
                    sp.getWhites() < min || sp.getWhites() > max ||
                    sp.getBlacks() < min || sp.getBlacks() > max) {
                return "Invalid input value. Please enter valid decimal numbers within the allowed range.";
            }
        }

        for (AbstractSciencePlan existing : sciencePlans) {
            if (!(existing instanceof SciencePlan)) continue;

            SciencePlan other = (SciencePlan) existing;

            if (other.getName() != null &&
                    sp.getName() != null &&
                    other.getName().equalsIgnoreCase(sp.getName())) {
                return "A science plan with this name already exists. Please use a different plan name.";
            }

            if (other.getTelescope() == sp.getTelescope()) {
                boolean overlaps =
                        !sp.getEndDate().isBefore(other.getStartDate()) &&
                                !sp.getStartDate().isAfter(other.getEndDate());

                if (overlaps) {
                    return "Selected date range conflicts with another scheduled plan for this telescope.";
                }
            }
        }

        // set status and add to the list
        if (sp.getStatus() == null) {
            sp.setStatus(AbstractSciencePlan.STATUS.SAVED);
        }

        try {
            sciencePlans.add(sp);
        } catch (Exception e) {
            return "Unable to save the science plan due to network or system error. Please try again later.";
        }
        return "Science plan created successfully.";

    }

    private boolean isCompatibleWithLegacyOCS(SciencePlan sp) {
        return true;
    }


    @Override
    public SciencePlan validateSciencePlan(AbstractSciencePlan sp, ScienceObserver so) {
        return null;
    }

    @Override
    public String submitSciencePlan(SciencePlan sciencePlan, Astronomer an) {

        if (sciencePlan == null) {
            return "No Science Plan created " +
                    "Returning to blank page with a 'Create Science Plan' button " +
                    "(go to Create Science Plan).";
        }

        AbstractSciencePlan.STATUS status = sciencePlan.getStatus();
        int planNo = sciencePlan.getPlanNo();

        switch (status) {
            case SAVED:
                return "This science plan is incomplete. Please complete and test it before submission. " +
                        "Returning to Science Plans list.";

            case TESTED:
                boolean ok = updateSciencePlanStatus(
                        planNo,
                        AbstractSciencePlan.STATUS.SUBMITTED
                );

                if (ok) {
                    sciencePlan.setStatus(AbstractSciencePlan.STATUS.SUBMITTED);
                    return "Science plan " + planNo +
                            " has been submitted to the OCS (status = SUBMITTED). " +
                            "Returning to Science Plans list.";
                } else {
                    return "Failed to submit the science plan due to a system error. " +
                            "Returning to Science Plans list.";
                }

            case SUBMITTED:

            case VALIDATED:

            case RUNNING:
            case COMPLETE:
                return "This science plan has already been submitted or executed. " +
                        "Returning to Science Plans list.";

            case INVALIDATED:
                return "This science plan has been invalidated and cannot be submitted. " +
                        "Returning to Science Plans list.";

            case CANCELLED:
                return "This science plan has been cancelled and cannot be submitted. " +
                        "Returning to Science Plans list.";

            default:
                return "This science plan cannot be submitted in its current status. " +
                        "Returning to Science Plans list.";
        }
    }

    @Override
    public boolean updateSciencePlanStatus(int planno, AbstractSciencePlan.STATUS stssp) {
        for (AbstractSciencePlan sp : sciencePlans) {
            if (sp.getPlanNo() == planno) {
                sp.setStatus(stssp);
                return true;
            }
        }
        return false;
    }

    @Override
    public String testSciencePlan(SciencePlan sciencePlan) {
        if (sciencePlan == null) {
            return "No science plan selected for testing.";
        }

        AbstractSciencePlan.STATUS status = sciencePlan.getStatus();
        int planNo = sciencePlan.getPlanNo();

        switch (status) {
            case SAVED:
                boolean ok = updateSciencePlanStatus(planNo, AbstractSciencePlan.STATUS.TESTED);
                if (ok) {
                    sciencePlan.setStatus(AbstractSciencePlan.STATUS.TESTED);
                    return "Science plan " + planNo + " has been tested successfully. (status = TESTED)";
                } else {
                    return "Failed to test the science plan due to a system error.";
                }

            case TESTED:
                return "This science plan has already been tested.";

            default:
                return "This science plan cannot be tested in its current status.";
        }
    }

    @Override
    public ObservingProgram createObservingProgram(AbstractSciencePlan sp, String opticsPrimary, double fStop,
                                                   double opticsSecondaryRMS, double scienceFoldMirrorDegree,
                                                   AbstractObservingProgramConfigs.FoldMirrorType scienceFoldMirrorType,
                                                   int moduleContent,
                                                   AbstractObservingProgramConfigs.CalibrationUnit calibrationUnit,
                                                   AbstractObservingProgramConfigs.LightType lightType,
                                                   AbstractTelePositionPair[] telePositionPair,
                                                   ScienceObserver so) {

        if (!(sp instanceof SciencePlan) || so == null) {
            // ตามสเปก: เกิด error → return null / throw ก็ได้
            System.out.println("Invalid science plan or science observer is null.");
            return null;
        }

        SciencePlan plan = (SciencePlan) sp;

        if (plan.getStatus() != AbstractSciencePlan.STATUS.VALIDATED) {
            System.out.println("Science plan " + plan.getPlanNo() + " is not VALIDATED.");
            return null;
        }

        boolean isGNZ = "GNZ".equalsIgnoreCase(opticsPrimary);
        boolean isGSZ = "GSZ".equalsIgnoreCase(opticsPrimary);

        if (!isGNZ && !isGSZ) {
            throw new IllegalArgumentException("opticsPrimary must be GNZ or GSZ");
        }

        if (isGNZ && (fStop < 1.8 || fStop > 8.1)) {
            throw new IllegalArgumentException("GNZ fStop must be in [1.8, 8.1]");
        }

        if (isGSZ && (fStop < 2.9 || fStop > 18.0)) {
            throw new IllegalArgumentException("GSZ fStop must be in [2.9, 18.0]");
        }

        boolean validRMS =
                (plan.getTelescope() == SciencePlan.TelescopeLocation.CHILE &&
                        opticsSecondaryRMS >= 5 && opticsSecondaryRMS <= 13)
                        ||
                        (plan.getTelescope() == SciencePlan.TelescopeLocation.HAWAII &&
                                opticsSecondaryRMS >= 5 && opticsSecondaryRMS <= 17);

        if (!validRMS) {
            throw new IllegalArgumentException("Invalid opticsSecondaryRMS for the telescope location.");
        }


        if (scienceFoldMirrorDegree < 30 || scienceFoldMirrorDegree > 45) {
            throw new IllegalArgumentException("scienceFoldMirrorDegree must be in [30, 45]");
        }


        if (moduleContent < 1 || moduleContent > 4) {
            throw new IllegalArgumentException("moduleContent must be between 1 and 4");
        }


        if (telePositionPair == null || telePositionPair.length == 0) {
            throw new IllegalArgumentException("At least one telePositionPair is required");
        }

        ObservingProgram op = new ObservingProgram();

        op.setSciencePlan(plan);
        op.setScienceObserver(so);

        op.setOpticsPrimary(opticsPrimary);
        op.setFStop(fStop);
        op.setOpticsSecondaryRMS(opticsSecondaryRMS);
        op.setScienceFoldMirrorDegree(scienceFoldMirrorDegree);
        op.setFoldMirrorType(scienceFoldMirrorType);
        op.setModuleContent(moduleContent);
        op.setCalibrationUnit(calibrationUnit);
        op.setLightType(lightType);
        op.setTelePositionPair(telePositionPair);

        observingPrograms.add(op);

        return op;
    }

    // Method that not used.

    @Override
    public void deleteAllSciencePlans() {
        sciencePlans.clear();
    }

    @Override
    public boolean deleteSciencePlanByNo(int planNo) {
        return sciencePlans.removeIf(sp -> sp.getPlanNo() == planNo);
    }

    @Override
    public String addUnavailableDate(Date datevalue) {
        return null;
    }

    @Override
    public String deleteUnavailableDate(Date datevalue) {
        return null;
    }

    @Override
    public ArrayList<Date> getAllObservationSchedule() {
        return null;
    }

    @Override
    public AstronomicalData getAstronomicalData(SciencePlan sciencePlan) throws IOException {
        return null;
    }

    @Override
    public AstronomicalData removeAstronomicalData(SciencePlan sciencePlan, int index) throws IOException {
        return null;
    }

    @Override
    public String accessTelescopeLiveView() throws IOException {
        return null;
    }

    @Override
    public String executeCommand(String command) {
        return null;
    }

    @Override
    public String getConfigurations() {
        return null;
    }

    @Override
    public boolean addConfiguration(String confFilePath) {
        return false;
    }

    @Override
    public boolean removeConfiguration(int confNo) {
        return false;
    }

    @Override
    public ObservingProgramConfigs.FoldMirrorType[] getFoldMirrorTypes() {
        return ObservingProgramConfigs.FoldMirrorType.values();
    }

    @Override
    public ObservingProgramConfigs.CalibrationUnit[] getCalibrationUnits() {
        return ObservingProgramConfigs.CalibrationUnit.values();
    }

    @Override
    public ObservingProgramConfigs.LightType[] getLightTypes() {
        return ObservingProgramConfigs.LightType.values();
    }

    @Override
    public boolean saveObservingProgram(AbstractObservingProgram op) {
        return false;
    }

    @Override
    public ObservingProgram getObservingProgramBySciencePlan(AbstractSciencePlan sp) {
        return null;
    }

    @Override
    public void getDefaultConfiguration() throws IOException {

    }

    @Override
    public void getCurrentConfiguration() throws IOException {

    }

    @Override
    public String updateConfiguration() throws FileNotFoundException {
        return null;
    }



}
