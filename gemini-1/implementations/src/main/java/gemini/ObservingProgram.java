package gemini;

import gemini.model.AbstractObservingProgram;
import gemini.model.AbstractObservingProgramConfigs;
import gemini.model.AbstractTelePositionPair;

public class ObservingProgram extends AbstractObservingProgram {

    private int programId;

    private SciencePlan sciencePlan;
    private ScienceObserver scienceObserver;

    private String opticsPrimary;
    private double fStop;
    private double opticsSecondaryRMS;
    private double scienceFoldMirrorDegree;

    private AbstractObservingProgramConfigs.FoldMirrorType foldMirrorType;
    private int moduleContent;
    private AbstractObservingProgramConfigs.CalibrationUnit calibrationUnit;
    private AbstractObservingProgramConfigs.LightType lightType;

    private AbstractTelePositionPair[] telePositionPair;

    // ===== Getters & Setters =====

    public int getProgramId() {
        return programId;
    }

    public void setProgramId(int programId) {
        this.programId = programId;
    }

    public SciencePlan getSciencePlan() {
        return sciencePlan;
    }

    public void setSciencePlan(SciencePlan sciencePlan) {
        this.sciencePlan = sciencePlan;
    }

    public ScienceObserver getScienceObserver() {
        return scienceObserver;
    }

    public void setScienceObserver(ScienceObserver scienceObserver) {
        this.scienceObserver = scienceObserver;
    }

    public String getOpticsPrimary() {
        return opticsPrimary;
    }

    public void setOpticsPrimary(String opticsPrimary) {
        this.opticsPrimary = opticsPrimary;
    }

    public double getFStop() {
        return fStop;
    }

    public void setFStop(double fStop) {
        this.fStop = fStop;
    }

    public double getOpticsSecondaryRMS() {
        return opticsSecondaryRMS;
    }

    public void setOpticsSecondaryRMS(double opticsSecondaryRMS) {
        this.opticsSecondaryRMS = opticsSecondaryRMS;
    }

    public double getScienceFoldMirrorDegree() {
        return scienceFoldMirrorDegree;
    }

    public void setScienceFoldMirrorDegree(double scienceFoldMirrorDegree) {
        this.scienceFoldMirrorDegree = scienceFoldMirrorDegree;
    }

    public AbstractObservingProgramConfigs.FoldMirrorType getFoldMirrorType() {
        return foldMirrorType;
    }

    public void setFoldMirrorType(AbstractObservingProgramConfigs.FoldMirrorType foldMirrorType) {
        this.foldMirrorType = foldMirrorType;
    }

    public int getModuleContent() {
        return moduleContent;
    }

    public void setModuleContent(int moduleContent) {
        this.moduleContent = moduleContent;
    }

    public AbstractObservingProgramConfigs.CalibrationUnit getCalibrationUnit() {
        return calibrationUnit;
    }

    public void setCalibrationUnit(AbstractObservingProgramConfigs.CalibrationUnit calibrationUnit) {
        this.calibrationUnit = calibrationUnit;
    }

    public AbstractObservingProgramConfigs.LightType getLightType() {
        return lightType;
    }

    public void setLightType(AbstractObservingProgramConfigs.LightType lightType) {
        this.lightType = lightType;
    }

    public AbstractTelePositionPair[] getTelePositionPair() {
        return telePositionPair;
    }

    public void setTelePositionPair(AbstractTelePositionPair[] telePositionPair) {
        this.telePositionPair = telePositionPair;
    }
}
