package gemini;

import gemini.model.AbstractSciencePlan;
import java.time.LocalDate;

public class SciencePlan extends AbstractSciencePlan {

    private int planId;
    private String name;
    private String creator;
    private double funding;
    private String objective;

    private LocalDate startDate;
    private LocalDate endDate;

    public enum TelescopeLocation {
        HAWAII, CHILE
    }
    private TelescopeLocation telescope;

    private String target; // target จาก star catalogue

    public enum FileType {
        PNG, JPEG, RAW
    }
    public enum FileQuality {
        LOW, FINE
    }
    public enum ColorType {
        COLOR_MODE, BW_MODE   // Color mode, B&W mode
    }

    private FileType fileType;
    private FileQuality fileQuality;
    private ColorType colorType;

    // decimal values
    private Double contrast;    // both
    private Double brightness;  // color only
    private Double saturation;  // color only
    private Double highlights;  // B&W only
    private Double exposure;    // both
    private Double shadows;     // B&W only
    private Double whites;      // B&W only
    private Double blacks;      // B&W only
    private Double luminance;   // color only
    private Double hue;         // color only

    // getter & setter
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCreator() { return creator; }
    public void setCreator(String creator) { this.creator = creator; }

    public double getFunding() { return funding; }
    public void setFunding(double funding) { this.funding = funding; }

    public String getObjective() { return objective; }
    public void setObjective(String objective) { this.objective = objective; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public TelescopeLocation getTelescope() { return telescope; }
    public void setTelescope(TelescopeLocation telescope) { this.telescope = telescope; }

    public String getTarget() { return target; }
    public void setTarget(String target) { this.target = target; }

    public FileType getFileType() { return fileType; }
    public void setFileType(FileType fileType) { this.fileType = fileType; }

    public FileQuality getFileQuality() { return fileQuality; }
    public void setFileQuality(FileQuality fileQuality) { this.fileQuality = fileQuality; }

    public ColorType getColorType() { return colorType; }
    public void setColorType(ColorType colorType) { this.colorType = colorType; }

    public Double getContrast() { return contrast; }
    public void setContrast(Double contrast) { this.contrast = contrast; }

    public Double getBrightness() { return brightness; }
    public void setBrightness(Double brightness) { this.brightness = brightness; }

    public Double getSaturation() { return saturation; }
    public void setSaturation(Double saturation) { this.saturation = saturation; }

    public Double getHighlights() { return highlights; }
    public void setHighlights(Double highlights) { this.highlights = highlights; }

    public Double getExposure() { return exposure; }
    public void setExposure(Double exposure) { this.exposure = exposure; }

    public Double getShadows() { return shadows; }
    public void setShadows(Double shadows) { this.shadows = shadows; }

    public Double getWhites() { return whites; }
    public void setWhites(Double whites) { this.whites = whites; }

    public Double getBlacks() { return blacks; }
    public void setBlacks(Double blacks) { this.blacks = blacks; }

    public Double getLuminance() { return luminance; }
    public void setLuminance(Double luminance) { this.luminance = luminance; }

    public Double getHue() { return hue; }
    public void setHue(Double hue) { this.hue = hue; }
}
