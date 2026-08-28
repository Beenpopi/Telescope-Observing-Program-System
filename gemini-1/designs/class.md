# Class Diagram

```mermaid

classDiagram
direction TB
    namespace StarSystemPackage{
        class StarSystem
    }

    namespace SciencePlanPackage{
        class SciencePlan
        class AbstractSciencePlan
        class STATUS
        class FileQuality
        class FileType
        class ColorType
        class TelescopeLocation
    }


    namespace UserPackage {
        class Person
        class AbstractAstronomer
        class AbstractScienceObserver
        class Astronomer
        class ScienceObserver
    }

    namespace InterfacePackage{
        class GeminiAPI
        class OCS
    }


    namespace ObservingProgramPackage{
        class ObservingProgramConfigs
        class ObservingProgram
        class AbstractObservingProgramConfigs
        class AbstractObservingProgram
        class AbstractTelePositionPair
        class FoldMirrorType
        class LightType
        class CalibrationUnit
    }

    class Person {
        - firstName : String
        - lastName : String
        - address : String
        - email : String
        + getFirstName() String
        + setFirstName(firstName) void
        + getLastName() String
        + setLastName(lastName) void
        + getAddress() String
        + setAddress(address) void
        + getEmail() String
        + setEmail(email) void
    }

    class AbstractAstronomer {
        <<abstract>>
        - id : int
        - institution : String
        + getId() int
        + setId(id) void
        + getInstitution() String
        + setInstitution(institution) void
    }

    class Astronomer {
        
    }

    class AbstractSciencePlan {
        <<abstract>>
        - planNo int
        - status STATUS

        + getPlanNo() int
        + setPlanNo(planNo int) void
        + getStatus() STATUS
        + setStatus(status STATUS) void
    }

    class STATUS {
        <<enum>>
        SAVED
        COMPLETE
        TESTED
        CANCELLED
        RUNNING
        SUBMITTED
        VALIDATED
        INVALIDATED
        CREATED
    }


    class SciencePlan {
        - planId : int
        - name : String
        - creator : String
        - funding : double
        - objective : String
        - startDate : LocalDate
        - endDate : LocalDate
        - telescope : TelescopeLocation
        - target : String
        - fileType : FileType
        - fileQuality : FileQuality
        - colorType : ColorType
        - contrast : Double
        - brightness : Double
        - saturation : Double
        - highlights : Double
        - exposure : Double
        - shadows : Double
        - whites : Double
        - blacks : Double
        - luminance : Double
        - hue : Double

        + getName() String
        + setName(name String) void
        + getCreator() String
        + setCreator(creator String) void
        + getFunding() double
        + setFunding(funding double) void
        + getObjective() String
        + setObjective(objective String) void
        + getStartDate() LocalDate
        + setStartDate(startDate LocalDate) void
        + getEndDate() LocalDate
        + setEndDate(endDate LocalDate) void
        + getTelescope() TelescopeLocation
        + setTelescope(telescope TelescopeLocation) void
        + getTarget() String
        + setTarget(target String) void
        + getFileType() FileType
        + setFileType(fileType FileType) void
        + getFileQuality() FileQuality
        + setFileQuality(fileQuality FileQuality) void
        + getColorType() ColorType
        + setColorType(colorType ColorType) void
        + getContrast() Double
        + setContrast(contrast Double) void
        + getBrightness() Double
        + setBrightness(brightness Double) void
        + getSaturation() Double
        + setSaturation(saturation Double) void
        + getHighlights() Double
        + setHighlights(highlights Double) void
        + getExposure() Double
        + setExposure(exposure Double) void
        + getShadows() Double
        + setShadows(shadows Double) void
        + getWhites() Double
        + setWhites(whites Double) void
        + getBlacks() Double
        + setBlacks(blacks Double) void
        + getLuminance() Double
        + setLuminance(luminance Double) void
        + getHue() Double
        + setHue(hue Double) void
    }

    class TelescopeLocation {
        <<enum>>
        HAWAII
        CHILE
    }

    class FileType {
        <<enum>>
        PNG
        JPEG
        RAW
    }

    class FileQuality {
        <<enum>>
        LOW
        FINE
    }

    class ColorType {
        <<enum>>
        COLOR_MODE
        BW_MODE
    }

    class AbstractScienceObserver {
        <<abstract>>
        - id : int
        - department : String
    }

    class ScienceObserver {
        + toString() String
    }

    class StarSystem {
        <<final>>
        + engName : String
        + area : double
        + quadrant : QUADRANT
        + startingLatitude : int
        + endingLatitude : int
        + month : int
        + CONSTELLATIONS(engName, area, quadrant, startingLatitude, endingLatitude, month)
        + getQuadrant() QUADRANT
        + getmonth() int
    }

    class GeminiAPI {
        <<interface>>

        + getAllSciencePlans() ArrayList
        + getSciencePlanByNo(planNo int) SP

        + createSciencePlan(sp SP, an AA) String
        + submitSciencePlan(sp SP, an AA) String
        + updateSciencePlanStatus(planno int, stssp STATUS) boolean
        + testSciencePlan(sp SP) String

        + deleteAllSciencePlans() void
        + deleteSciencePlanByNo(planNo int) boolean

        + addUnavailableDate(datevalue Date) String
        + deleteUnavailableDate(datevalue Date) String
        + getAllObservationSchedule() ArrayList

        + getAstronomicalData(sp SP) AAD
        + removeAstronomicalData(sp SP, index int) AAD
        + accessTelescopeLiveView() String

        + executeCommand(command String) String
        + getConfigurations() String
        + addConfiguration(confFilePath String) boolean
        + removeConfiguration(confNo int) boolean

        + getFoldMirrorTypes() FoldMirrorType[]
        + getCalibrationUnits() CalibrationUnit[]
        + getLightTypes() LightType[]

        + createObservingProgram(...) OP
        + validateSciencePlan(sp AbstractSciencePlan, so AS) SP
        + saveObservingProgram(op AbstractObservingProgram) boolean
        + getObservingProgramBySciencePlan(sp AbstractSciencePlan) OP

        + getDefaultConfiguration() void
        + getCurrentConfiguration() void
        + updateConfiguration() String
    }

    class OCS {
        - sciencePlan : List
        - observingPrograms : List
        - draftSciencePlans : List

        + addSciencePlanForTest(sp : SciencePlan) void
        + selectMenu() void

        + getAllSciencePlans() ArrayList
        + getSciencePlanByNo(planNo : int) SciencePlan
        + getAllDraftSciencePlans() List

        + createSciencePlan(sp : SciencePlan, an : Astronomer) String
        + isCompatibleWithLegacyOCS(sp : SciencePlan) boolean
        + validateSciencePlan(sp : AbstractSciencePlan, so : ScienceObserver) SciencePlan
        + submitSciencePlan(sciencePlan : SciencePlan, an : Astronomer) String
        + updateSciencePlanStatus(planno : int, stssp : STATUS) boolean
        + testSciencePlan(sciencePlan : SciencePlan) String

        + createObservingProgram() ObservingProgram

    }


    class AbstractObservingProgram {
        <<Abstract>>
       }

    class ObservingProgram {
        - programId : int

        - sciencePlan : SciencePlan
        - scienceObserver : ScienceObserver

        - opticsPrimary : String
        - fStop : double
        - opticsSecondaryRMS : double
        - scienceFoldMirrorDegre : double

        - foldMirrorType : AbstractObservingProgramConfigs.FoldMirrorType
        - moduleContent : int
        - calibrationUnit : AbstractObservingProgramConfigs.CalibrationUnit
        - lightType : AbstractObservingProgramConfigs.LightType

        - telePositionPair : AbstractTelePositionPair[]

        + getProgramId() int
        + setProgramId(programId : int) void

        + getSciencePlan() SciencePlan
        + setSciencePlan(sciencePlan : SciencePlan) void

        + getScienceObserver() ScienceObserver
        + setScienceObserver(scienceObserver : ScienceObserver) void

        + getOpticsPrimary() String
        + setOpticsPrimary(opticsPrimary : String) void

        + getFStop() double
        + setFStop(fStop : double) void

        + getOpticsSecondaryRMS() double
        + setOpticsSecondaryRMS(opticsSecondaryRMS : double) void

        + getScienceFoldMirrorDegree() double
        + setScienceFoldMirrorDegree(scienceFoldMirrorDegree : double) void

        + getFoldMirrorType() AbstractObservingProgramConfigs.FoldMirrorType
        + setFoldMirrorType(foldMirrorType : AbstractObservingProgramConfigs.FoldMirrorType) void

        + getModuleContent() int
        + setModuleContent(moduleContent : int) void

        + getCalibrationUnit() AbstractObservingProgramConfigs.CalibrationUnit
        + setCalibrationUnit(calibrationUnit : AbstractObservingProgramConfigs.CalibrationUnit) void

        + getLightType() AbstractObservingProgramConfigs.LightType
        + setLightType(lightType : AbstractObservingProgramConfigs.LightType) void

        + getTelePositionPair() AbstractTelePositionPair[]
        + setTelePositionPair(telePositionPair : AbstractTelePositionPair[]) void

    }

    class AbstractObservingProgramConfigs {
        - foldMirrorType : FoldMirrorType[]
        - calibrationUnit : CalibrationUnit[]
        - lightType : LightType[]
        + AbstractObservingProgramConfigs()
        + getFoldMirrorType() FoldMirrorType[]
        + getCalibrationUnit() CalibrationUnit[]
        + getLightType() LightType[]
    }

    class ObservingProgramConfigs {
        + ObservingProgramConfigs()
    }

    class FoldMirrorType {
        <<enum>>
        + REFLECTIVE_CONVERGING_BEAM
        + CASSEGRAIN_FOCUS
    }

    class CalibrationUnit {
        <<enum>>
        + Argon
        + Xenon
        + ThAr
        + CuAr
    }

    class LightType {
        <<enum>>
        + MaunaKeaSkyEmission
        + CerroPachonSkyEmission
    }

    class AbstractTelePositionPair {
        - direction : double
        - degree : double
        + AbstractTelePositionPair(direction, degree)
        + getDirection() double
        + getDegree() double
        + toString() String
    }


    %% --- RELATIONSHIPS ---
    Person <|-- AbstractScienceObserver
    Person <|-- AbstractAstronomer  
    AbstractSciencePlan <|-- SciencePlan
    AbstractAstronomer <|-- Astronomer
    ObservingProgramConfigs --|> AbstractObservingProgramConfigs
    AbstractScienceObserver <|-- ScienceObserver
    AbstractObservingProgram <|-- ObservingProgram


    OCS ..|> GeminiAPI
    SciencePlan "0..*" -- "1" OCS: contains
    ScienceObserver "0..*" -- "1" OCS: control
    ObservingProgram "0..*" -- "1" OCS: contains
    Astronomer "0..*" -- "1" OCS: control
    ObservingProgram ..> AbstractObservingProgramConfigs : uses
    ObservingProgram ..> AbstractTelePositionPair : uses

    AbstractObservingProgramConfigs "0..*" o-- "1" FoldMirrorType: contains
    AbstractObservingProgramConfigs "0..*" o-- "1" LightType: contains
    AbstractObservingProgramConfigs "0..*" o-- "1" CalibrationUnit: contains
    STATUS --* AbstractSciencePlan
    SciencePlan o-- TelescopeLocation: contains
    SciencePlan o-- FileType: contains
    SciencePlan o-- FileQuality: contains
    SciencePlan o-- ColorType: contains

    SciencePlan "1" -- "1..*" StarSystem : targets

    ObservingProgram "1" -- "1" SciencePlan : uses
    ObservingProgram "1" -- "1" ObservingProgramConfigs : has

 ```
