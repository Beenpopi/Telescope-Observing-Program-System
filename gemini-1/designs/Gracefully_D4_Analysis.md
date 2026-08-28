# Class Diagram

```mermaid
classDiagram
direction TB
    namespace UserPackage {
        class Person
        class AbstractAstronomer
        class AbstractScienceObserver
        class Astronomer
        class ScienceObserver
    }
    
    namespace DataProcessingPackage{
        class AbstractAstronomicalData
        class AstronomicalData
    }

    namespace SciencePlanPackage{
        class SciencePlan
        class AbstractSciencePlan
        class STATUS
    }

    namespace StarSystemPackage{
        class StarSystem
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
        + Person(firstName, lastName, address, email)
        + Person()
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
        + AbstractAstronomer(firstName, lastName, address, email, id, institution)
        + AbstractAstronomer()
        + getId() int
        + setId(id) void
        + getInstitution() String
        + setInstitution(institution) void
    }

    class Astronomer {
        + Astronomer(firstName, lastName, address, email, id, institution)
        + Astronomer()
    }

    class AbstractSciencePlan {
        <<abstract>>
        - planId : int
        - planName : String
        - creator : String
        - funding : double
        - objective : String
        - startDate : Date
        - endDate : Date
        - telescopeAssigned : String
        - target : String
        - status : STATUS
        + AbstractSciencePlan(planId, planName, creator, funding, objective, startDate, endDate, telescopeAssigned, target, status)
        + AbstractSciencePlan()
        + getPlanId() int
        + setPlanId(planId) void
        + getPlanName() String
        + setPlanName(planName) void
        + getCreator() String
        + setCreator(creator) void
        + getFunding() double
        + setFunding(funding) void
        + getObjective() String
        + setObjective(objective) void
        + getStartDate() Date
        + setStartDate(startDate) void
        + getEndDate() Date
        + setEndDate(endDate) void
        + getTelescopeAssigned() String
        + setTelescopeAssigned(telescopeAssigned) void
        + getTarget() String
        + setTarget(target) void
        + getStatus() STATUS
        + setStatus(status) void
    }

    class STATUS {
        <<enum>>
        + CREATED
        + TESTED
        + SUBMITTED
        + VALIDATED
        + RUNNING
        + INVALIDATED
        + COMPLETE
        + CANCELLED
    }

    class SciencePlan {
        - name : String
        + SciencePlan(planId, planName, creator, funding, objective, startDate, endDate, telescopeAssigned, target, status)
        + SciencePlan()
        + getName() String
        + setName(planName) void
    }

    class AbstractAstronomicalData {
        <<abstract>>
        - fileType : String
        - fileQuality : String
        - colorType : String
        - contrast : double
        - brightness : double
        - saturation : double
        - highlights : double
        - exposure : double
        - shadows : double
        - whites : double
        - blacks : double
        - luminance : double
        - hue : double
        + AbstractAstronomicalData(fileType, fileQuality, colorType, contrast, brightness, saturation, highlights, exposure, shadows, whites, blacks, luminance, hue)
        + AbstractAstronomicalData()
        + getFileType() String
        + getFileQuality() String
        + getColorType() String
        + getContrast() double
        + getBrightness() double
        + getSaturation() double
        + getHighlights() double
        + getExposure() double
        + getShadows() double
        + getWhites() double
        + getBlacks() double
        + getLuminance() double
        + getHue() double
        + setFileType(String) void
        + setFileQuality(String) void
        + setColorType(String) void
        + setContrast(double) void
        + setBrightness(double) void
        + setSaturation(double) void
        + setHighlights(double) void
        + setExposure(double) void
        + setShadows(double) void
        + setWhites(double) void
        + setBlacks(double) void
        + setLuminance(double) void
        + setHue(double) void
    }

    class AstronomicalData {
        + AstronomicalData(fileType, fileQuality, colorType, contrast, brightness, saturation, highlights, exposure, shadows, whites, blacks, luminance, hue)
        + AstronomicalData()
    }

    class AbstractScienceObserver {
        <<abstract>>
        - id : int
        - department : String
        + AbstractScienceObserver(firstName, lastName, address, email, id, department)
        + AbstractScienceObserver()
        + getId() int
        + setId(id) void
        + getDepartment() String
        + setDepartment(department) void
    }

    class ScienceObserver {
        + ScienceObserver(firstName, lastName, address, email, id, department)
        + ScienceObserver()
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
        + StarSystem()
    }

    class GeminiAPI {
        <<interface>>
        + getAllSciencePlans() ArrayList
        + getSciencePlanByNo(planId) SP
        + createSciencePlan(sciencePlan, an) String
        + submitSciencePlan(sciencePlan, an) String
        + updateSciencePlanStatus(planId, stssp) boolean
        + testSciencePlan(sciencePlan) String
        + deleteAllSciencePlans() void
        + deleteSciencePlanByNo(planId) boolean
        + addUnavailableDate(datevalue) String
        + deleteUnavailableDate(datevalue) String
        + getAllObservationSchedule() ArrayList
        + getAstronomicalData(sciencePlan) AAD
        + removeAstronomicalData(sciencePlan, index) AAD
        + accessTelescopeLiveView() String
        + executeCommand(command) String
        + getConfigurations() String
        + addConfiguration(confFilePath) boolean
        + removeConfiguration(confNo) boolean
        + getFoldMirrorTypes() FoldMirrorType[]
        + getCalibrationUnits() CalibrationUnit[]
        + getLightTypes() LightType[]
        + createObservingProgram(sp, opticsPrimary, fStop, opticsSecondaryRMS, scienceFoldMirrorDegree, scienceFoldMirrorType, moduleContent, calibrationUnit, lightType, telePositionPair, so) ObservingProgram
        + validateSciencePlan(sp, so) ObservingProgram
        + saveObservingProgram(op) boolean
        + getObservingProgramBySciencePlan(sp) ObservingProgram
        + getDefaultConfiguration() void
        + getCurrentConfiguration() void
        + updateConfiguration() String
    }

    class OCS {
        + selectMenu() String
        + getAllSciencePlans() ArrayList
        + getSciencePlanByNo(planId) SciencePlan
        + createSciencePlan(sciencePlan, an) String
        + submitSciencePlan(sciencePlan, an) String
        + updateSciencePlanStatus(planId, stssp) boolean
        + testSciencePlan(sciencePlan) String
        + deleteAllSciencePlans() void
        + deleteSciencePlanByNo(planId) boolean
        + addUnavailableDate(datevalue) String
        + deleteUnavailableDate(datevalue) String
        + getAllObservationSchedule() ArrayList
        + getAstronomicalData(sciencePlan) AstronomicalData
        + removeAstronomicalData(sciencePlan, index) AstronomicalData
        + accessTelescopeLiveView() String
        + executeCommand(command) String
        + getConfigurations() String
        + addConfiguration(confFilePath) boolean
        + removeConfiguration(confNo) boolean
        + getFoldMirrorTypes() FoldMirrorType[]
        + getCalibrationUnits() CalibrationUnit[]
        + getLightTypes() LightType[]
        + createObservingProgram(sp, opticsPrimary, fStop, opticsSecondaryRMS, scienceFoldMirrorDegree, scienceFoldMirrorType, moduleContent, calibrationUnit, lightType, telePositionPair, so) ObservingProgram
        + checkObservingDetail() boolean
        + validateSciencePlan(sp, so) ObservingProgram
        + saveObservingProgram(op) boolean
        + getObservingProgramBySciencePlan(sp) ObservingProgram
        + getDefaultConfiguration() void
        + getCurrentConfiguration() void
        + updateConfiguration() String
        + isCompatibleWithLegacyOCS() String
        + addSciencePlanForTest() void
        + getAllDraftSciencePlan() SciencePlan
    }

    class AbstractObservingProgram {
        - geminiLocation : String
        - opticsPrimary : String
        - fStop : double
        - opticsSecondaryRMS : double
        - scienceFoldMirrorDegree : double
        - moduleContent : int
        + AbstractObservingProgram(geminiLocation, opticsPrimary, fStop, opticsSecondaryRMS, scienceFoldMirrorDegree, moduleContent)
        + AbstractObservingProgram()
        + getGeminiLocation() String
        + getOpticsPrimary() String
        + getFStop() double
        + getOpticsSecondaryRMS() double
        + getScienceFoldMirrorDegree() double
        + getModuleContent() int
        + setGeminiLocation(geminiLocation) void
        + setOpticsPrimary(opticsPrimary) void
        + setFStop(fStop) void
        + setOpticsSecondaryRMS(opticsSecondaryRMS) void
        + setScienceFoldMirrorDegree(scienceFoldMirrorDegree) void
        + setModuleContent(moduleContent) void
    }

    class ObservingProgram {
        + ObservingProgram(geminiLocation, opticsPrimary, fStop, opticsSecondaryRMS, scienceFoldMirrorDegree, moduleContent)
        + ObservingProgram()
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
    AbstractAstronomicalData <|-- AstronomicalData
    AbstractAstronomer <|-- Astronomer
    ObservingProgramConfigs --|> AbstractObservingProgramConfigs
    AbstractScienceObserver <|-- ScienceObserver
    AbstractObservingProgram <|-- ObservingProgram


    OCS ..|> GeminiAPI
    SciencePlan "0..*" -- "1" OCS: contains
    ScienceObserver "0..*" -- "1" OCS: control
    ObservingProgram "0..*" -- "1" OCS: contains
    Astronomer "0..*" -- "1" OCS: control

    ObservingProgramConfigs "0..*" o-- "1" FoldMirrorType: contains
    ObservingProgramConfigs "0..*" o-- "1" LightType: contains
    ObservingProgramConfigs "0..*" o-- "1" CalibrationUnit: contains
    STATUS --* AbstractSciencePlan

    SciencePlan "1" -- "1..*" StarSystem : targets
    SciencePlan "1" -- "0..*" AstronomicalData : has

    ObservingProgram "1" -- "1" SciencePlan : uses
    ObservingProgram "1" -- "1" ObservingProgramConfigs : has
    ObservingProgram "1" -- "0..*" AbstractTelePositionPair : has
 ```
---

# Use Case #1: Create Science Plan
### Activity Diagram
```mermaid
---
title: Create a Science Plan 
---
stateDiagram

fillInDetail: Astronomer start fill-in all details
selectCreateSciPlan: Astronomer select Create Science Plan menu
displayPage: System display 'Create Science Plan' page
clickNewPlan: Astronomer select 'create a new plan' button
popUpForm: System show the create science plan form
selectDataProcessing: Astronomer select data processing requirements
fillInDataProcessing: Astronomer fill-in all data processing requirements
valiDataProcess: (sub-activity) System validate filled-in data processing 
clickSave: Astronomer click "save science plan" button to create the science plan
Intererror: System display Error “Unable to save the science plan due to network or system error. Please try again later."
noRequire: System create science plan succesfully
Require: System display Error “Please complete all required fields before saving the science plan.”
DraftChoice: Astronomer want to save as draft or not?
checkErrorDetail:((sub-activity)) System validate detail
Connectchoice: System check the connection
SaveDraftSuccess: System save the drafted science plan
inputNotCompatible: System display "Input data is not compatible with the legacy OCS system."
checkInput : System verify inputs are compatible.
Missing: System check all value is filled-in or missing.

[*] --> selectCreateSciPlan
selectCreateSciPlan --> displayPage
displayPage --> clickNewPlan
clickNewPlan --> popUpForm
popUpForm --> fillInDetail
fillInDetail --> checkErrorDetail
checkErrorDetail --> selectDataProcessing
selectDataProcessing --> fillInDataProcessing
fillInDataProcessing --> valiDataProcess
valiDataProcess --> clickSave


clickSave --> Missing
Connectchoice --> noRequire: connection successful
Connectchoice --> Intererror: connection lost

Missing --> checkInput: Fill in all require field.
checkInput --> Connectchoice : valid all inputs
checkInput --> inputNotCompatible : invalid input type
Missing --> Require: Missing require fill

inputNotCompatible --> [*]
Intererror --> [*]
noRequire --> [*]
SaveDraftSuccess --> [*]

Require --> DraftChoice: 
DraftChoice --> SaveDraftSuccess: Yes
DraftChoice --> fillInDetail: No


```
---
```mermaid
---
title: Validate detail (sub-activity)
---
stateDiagram

fixFunding: System display "Funding amount must be a positive numerical value."
fixDate: System display "Start date cannot be after the end date".
fixDate2: System display "Selected date range conflicts with another scheduled plan for this telescope".
fixStar: System display "Selected target not found in the star catalogue. Please choose a valid target."

valiName: System validate plan name
fixPlanName: System display "Please use a different plan name."
editName: Astronomer edit plan name
editFunding: Astronomer edit funding field
editDate: Astronomer edit start date and end date
editStar: Astronomer edit star list
valiFunding: System validate funding field
valiDate: System validate date
valiStar: System validate targeted star

state "Name Validation" as NameGroup {
    [*] --> valiName
    valiName --> fixPlanName : Plan name was already existed
    fixPlanName --> editName
    editName --> valiName
}
valiName --> valiFunding: Plan name is valid

state "Funding Validation" as FundingGroup {
    valiFunding --> fixFunding : non-numeric or negative value
    fixFunding --> editFunding
    editFunding --> valiFunding
}
valiFunding --> valiDate: Funding is valid

state "Date Validation" as DateGroup {
    valiDate --> fixDate : start date after end date
    valiDate --> fixDate2 : selected period overlaps
    fixDate --> editDate
    fixDate2 --> editDate
    editDate --> valiDate
}
valiDate -->  valiStar: Telescope is valid

state "Star Validation" as StarGroup {
    valiStar --> fixStar : Star(s) is not in the list.
    fixStar --> editStar
    editStar --> valiStar
}
valiStar --> [*] : Star(s) is valid
```
---
```mermaid
---
title: Validate Data Processing requirement (sub-activity)
---
stateDiagram

vaFileType: System validate file type to accept only PNG, JPEG, RAW
vaFileQua: System validate file quality to accept only low, fine
vaColor: System validate color type to accept only B&W, Color
checkColor: System check the color mode
vaCM: (Sub-activity) System validate the required color mode parameters
vaBWM: (Sub-activity) System validate the required B&W mode parameters
dis1: System display "File type is not PNG, JPEG, or RAW"
dis2: System display "File quality is not low or fine"
dis3: System display "Color type is not B&W or Color"

fixFileT: Astronomer edit file type
fixFileQua: Astronomer edit file quality
fixColorT: Astronomer edit color type

[*] --> vaFileType

%% Correct flows
vaFileType --> vaFileQua: valid file type
vaFileQua --> vaColor: valid file quality
vaColor --> checkColor: valid color type

%% Decision → go to Color or B&W
checkColor --> vaCM: [Color]
checkColor --> vaBWM: [B&W]
vaCM --> [*]
vaBWM --> [*]

%% Error flows
vaFileType --> dis1: invalid file type
dis1 --> fixFileT
fixFileT --> vaFileType

vaFileQua --> dis2: invalid file quality
dis2 --> fixFileQua
fixFileQua --> vaFileQua

vaColor --> dis3: invalid color type
dis3 --> fixColorT
fixColorT --> vaColor

```
---
```mermaid
---
title: Validate Data Processing requirement (Color mode parameter validation) <Sub-activity>
---
stateDiagram-v2


vaCon1: System validate contrast level to accept positive numerical value (0-100)
vaBright: System validate brightness level to accept positive numerical value (0-100)
vaSat: System validate saturation level to accept positive numerical value (0-100)
vaEx1: System validate exposure level to accept positive numerical value (0-100)
vaLu: System validate luminance level to accept positive numerical value (0-100)
vaHue: System validate hue level to accept positive numerical value (0-100)

dis4: System display "Invalid input value. Please enter valid decimal numbers within allowed range."
dis5: System display "Invalid input value. Please enter valid decimal numbers within allowed range."
dis6: System display "Invalid input value. Please enter valid decimal numbers within allowed range."
dis7: System display "Invalid input value. Please enter valid decimal numbers within allowed range."
dis8: System display "Invalid input value. Please enter valid decimal numbers within allowed range."
dis9: System display "Invalid input value. Please enter valid decimal numbers within allowed range."

fixCon1: Astronomer edit contrast value
fixBright: Astronomer edit brightness value
fixSat: Astronomer edit saturation value
fixEx1: Astronomer edit exposure value
fixLu: Astronomer edit luminance value
fixHue: Astronomer edit hue value

[*] --> vaCon1

vaCon1 --> vaBright
vaBright --> vaSat
vaSat --> vaEx1
vaEx1 --> vaLu
vaLu --> vaHue
vaHue --> [*]

vaCon1 --> dis4: invalid number
dis4 --> fixCon1
fixCon1 --> vaCon1

vaBright --> dis5: invalid number
dis5 --> fixBright
fixBright --> vaBright

vaSat --> dis6: invalid number
dis6 --> fixSat
fixSat --> vaSat

vaEx1 --> dis7: invalid number
dis7 --> fixEx1
fixEx1 --> vaEx1

vaLu --> dis8: invalid number
dis8 --> fixLu
fixLu --> vaLu

vaHue --> dis9: invalid number
dis9 --> fixHue
fixHue --> vaHue
```
---
```mermaid
---
title: Validate Data Processing requirement (BN&W mode parameter validation) <Sub-activity>
---
stateDiagram-v2

checkColor: System check the color mode

vaCon2: System validate contrast level to accept positive numerical value (0-100)
vaHigh: System validate highlight level to accept positive numerical value (0-100)
vaEx2: System validate exposure level to accept positive numerical value (0-100)
vaSha: System validate shadow level to accept positive numerical value (0-100)
vaWhite: System validate white level to accept positive numerical value (0-100)
vaBlack: System validate black level to accept positive numerical value (0-100)

dis10: System display "Invalid input value. Please enter valid decimal numbers within allowed range."
dis11: System display "Invalid input value. Please enter valid decimal numbers within allowed range."
dis12: System display "Invalid input value. Please enter valid decimal numbers within allowed range."
dis13: System display "Invalid input value. Please enter valid decimal numbers within allowed range."
dis14: System display "Invalid input value. Please enter valid decimal numbers within allowed range."
dis15: System display "Invalid input value. Please enter valid decimal numbers within allowed range."

fixCon2: Astronomer edit contrast value
fixHigh: Astronomer edit highlight value
fixEx2: Astronomer edit exposure value
fixSha: Astronomer edit shadow value
fixWhite: Astronomer edit white value
fixBlack: Astronomer edit black value

[*] --> vaCon2
vaCon2 --> vaHigh
vaHigh --> vaEx2
vaEx2 --> vaSha
vaSha --> vaWhite
vaWhite --> vaBlack
vaBlack --> [*]

vaCon2 --> dis10: invalid number
dis10 --> fixCon2
fixCon2 --> vaCon2

vaHigh --> dis11: invalid number
dis11 --> fixHigh
fixHigh --> vaHigh

vaEx2 --> dis12: invalid number
dis12 --> fixEx2
fixEx2 --> vaEx2

vaSha --> dis13: invalid number
dis13 --> fixSha
fixSha --> vaSha

vaWhite --> dis14: invalid number
dis14 --> fixWhite
fixWhite --> vaWhite

vaBlack --> dis15: invalid number
dis15 --> fixBlack
fixBlack --> vaBlack

```
---
### Sequence Diagram
```mermaid
sequenceDiagram
    actor A as Astronomer
    participant OCS as OCS
    participant SP as SciencePlan
    participant AD as AstronomicalData
    participant SS as StarSystem

    %% 1. Astronomer selects menu
    A->>OCS: selectMenu("Create Science Plan")
    OCS-->>A: "Create Science Plan" page

    %% 2. Astronomer requests a new science plan
    A->>OCS: click 'create a new science plan'
    OCS->>SP: SciencePlan()
    SP-->>OCS: science plan(planId, creator)
    OCS-->>A: show empty form (planId, planName, creator, funding, objective, dates, telescope, target)

    %% 3. Loop: fill and correct plan details until valid
    loop Fill and correct plan details until valid
        A->>OCS: fill-in plan details (planName, funding, objective, dates, telescope, target)
        OCS->>OCS: getPlanName()
        OCS-->>OCS: Check existing SciencePlan name
        OCS->>OCS: Check funding value
        OCS->>OCS: Check date
        OCS->>OCS: getAllSciencePlans()
        OCS-->>OCS: Check schedule conflict for this telescope
        OCS->>SS: getTarget()


        alt Plan name already exists
            OCS-->>A: Show error message (A science plan with this name already exists. Please use a different plan name.)

        else Funding non-numeric or negative
            OCS-->>A: Show error message (Funding amount must be a positive numerical value.)

        else Start date after end date
            OCS-->>A: Show erroe message (Start date cannot be after the end date.)

        else Observation overlaps another plan
            OCS-->>A: Show error message (Selected date range conflicts with another scheduled plan for this telescope.)

        else Target not found in star catalogue
            SS-->>OCS: target not found
            OCS-->>A: Show error message (Selected target not found in the star catalogue. Please choose a valid target.)

        else Details valid
            OCS->>SP: setPlanName(planName)
            OCS->>SP: setFunding(funding)
            OCS->>SP: setObjective(objective)
            OCS->>SP: setStartDate(startDate)
            OCS->>SP: setEndDate(endDate)
            OCS->>SP: setTelescopeAssigned(telescope)
            OCS->>SP: setTarget(target)
            OCS-->>A: Plan details accepted and create succesfully.
        end
    end

    %% 4. Loop: fill and correct data processing until valid
    loop Fill and correct data processing until valid
        A->>OCS: fill-in data processing (fileType, fileQuality, colorType, Contrast, Brightness, <br/> Saturation, Highlights, Exposure, Shadows, Whites, Blacks, Luminance, Hue)
        OCS->>AD: AstronomicalData(fileType, fileQuality, colorType, Contrast, Brightness, <br/> Saturation, Highlights, Exposure, Shadows, Whites, Blacks, Luminance, Hue)
        AD-->>OCS: AstronomicalData created
        OCS->>OCS: Check numeric ranges
        OCS->>OCS: Check required fields for mode

        alt Invalid numeric values
            OCS-->>A: Show error message (Invalid input value. Please enter valid decimal numbers within the allowed range)

        else Missing dependent values for selected mode
            OCS-->>A: Show error message (Please complete all required fields for the selected data processing mode.)

        else Data processing valid
            OCS-->>A: Data processing requirements accepted.
        end
    end

    %% 5. Astronomer saves the science plan
    A->>OCS: createSciencePlan(sciencePlan, an)

    alt Required fields missing
        OCS-->>A: Please complete all required fields before saving.
       

        alt Save as draft
            A->>OCS: createSciencePlan(sciencePlan, an)
            OCS->>SP: setStatus(CREATED)
            OCS-->>A: Plan saved as draft (marked incomplete)

        else Do not save as draft
            A-->OCS: Not save
            OCS-->>A: Return to editing form.
        end

    else All required fields filled
        OCS->>OCS: isCompatibleWithLegacyOCS()
        OCS-->>OCS: Check compatibility
        alt Input not compatible with legacy OCS
            OCS-->>A: Show error message (Input data is not compatible with the legacy OCS system.)

        else System loses connection while saving
            OCS-->>A: Show error message <br/> (Unable to save the science plan due to network or system error. Please try again later.)

        else Science plan saved successfully
            OCS->>SP: setStatus(CREATED)
            OCS-->>A: Science plan created successfully.
        end
    end



```
# Use Case #2: Submit Science Plan
### Activity Diagram
```mermaid
---
title: Submit Science Plan
---

stateDiagram-v2
    [*] --> SelectSciencePlansMenu
    SelectSciencePlansMenu: Astronomer selects "Science Plans" menu
    SelectSciencePlansMenu --> DisplaySciencePlans
    DisplaySciencePlans: System displays list of science plans (with filter by status)

    state HasPlans <<choice>>
    DisplaySciencePlans --> HasPlans
    HasPlans --> SelectPlan: have created plan
    HasPlans --> NoPlansPage: No created plan

    NoPlansPage: System shows blank page with button "Create Science Plan"
    NoPlansPage --> GoToCreateSciencePlan
    GoToCreateSciencePlan: Go to "Create Science Plan" use case
    GoToCreateSciencePlan --> [*]


    state PlanStatus <<choice>>
    SelectPlan: Astronomer selects a plan from the list
    SelectPlan --> PlanStatus
    PlanStatus --> ErrorIncomplete: [Status = CREATED]
    PlanStatus --> AskForConfirmation: [Status = TESTED]
    PlanStatus --> ErrorAlreadySubmitted: [Status in {SUBMITTED, VALIDATED, RUNNING}]
    

    ErrorIncomplete: System displays “This science plan is incomplete. Please complete and test it before submission.”
    ErrorAlreadySubmitted: System displays “This science plan has already been submitted or executed.”
    ErrorIncomplete --> GoToTestSciencePlan
    GoToTestSciencePlan: Go to "Test a science plan" use case
    GoToTestSciencePlan --> [*]

    ErrorAlreadySubmitted --> [*]

    state ConfirmChoice <<choice>>
    AskForConfirmation --> ConfirmChoice
    AskForConfirmation: System asks for confirmation of submission

    ConfirmChoice --> DisplaySciencePlans: Cancel
    ConfirmChoice --> SubmitPlan: Confirm

    SubmitPlan: System submits plan to OCS (status becomes SUBMITTED)
    SubmitPlan --> [*]
  ```

  ---
### Sequence Diagram
```mermaid
sequenceDiagram
    actor Astronomer
    participant OCS
    participant SP as SciencePlan

    
    Astronomer->>OCS: selectMenu()
    OCS-->>Astronomer: "Science Plans" page
    Astronomer->>OCS: select "Science Plans" menu
    activate OCS
    OCS->>OCS: getAllSciencePlans()
    
    alt If no plans exist
        OCS-->>Astronomer: Show blank page and create button (createSciencePlan(sciencePlan))
        Astronomer->>OCS: Select "Create New Plan" button
        
        else  Plans exist
        OCS-->>Astronomer: display list of science plans
    deactivate OCS

    opt Filter Plans by Status
        Astronomer->>OCS: select status filter (e.g. TESTED)
        activate OCS
        OCS-->>Astronomer: display filtered list
        deactivate OCS
    end
        end
    Astronomer->>OCS: select plan to submit (planId)
    activate OCS
    OCS->>OCS: getSciencePlanByNo(planId)
    OCS->>SP: getStatus()
    activate SP
    SP-->>OCS: return currentStatus
    deactivate SP

    alt Status is CREATED (Not Tested)
        OCS-->>Astronomer: Show error message : "This science plan is incomplete. Please complete and test it before submission." 
    else Status is SUBMITTED, VALIDATED or RUNNING
        OCS-->>Astronomer: Show error message : "This science plan has already been submitted or executed." 
    else Status is TESTED
        OCS-->>Astronomer: Ask for confirmation

        alt Astronomer Cancels
            Astronomer->>OCS: Select "Cancel"
            OCS-->>Astronomer:  Return to Science Plans page
        else Astronomer Confirms
            Astronomer->>OCS: Select "Confirm"
            
            OCS->>OCS: submitSciencePlan(sciencePlan, astronomer)
            activate OCS
                OCS->>OCS: updateSciencePlanStatus(planId, SUBMITTED)
                OCS->>SP: setStatus(SUBMITTED)
                activate SP
                SP-->>OCS: status updated
                deactivate SP
            deactivate OCS

            OCS-->>Astronomer: Display success message
        end
    end
    deactivate OCS
```
# Use Case #3: Create Observing Program
### Activity Diagram
```mermaid
---
title: Create an observing program
---
stateDiagram
  direction TB

NavtoPage: The science observer navigates to the "Create an Observing Program" page
state Novalidate <<choice>>
Error: System displays "No validated science plans found"

state Missre <<choice>>
prompt: The system prompts the science observer to enter the necessary information before proceeding

state Errors <<choice>>
state EndErrors <<choice>>
NoConfirm: The system displays an appropriate error message and logs the issue
PresentList: The system presents a list of validated science plans
SelectValidatePlan: The science observer selects a validated science plan
LoadSelectPlan: The system loads the selected science plan
EnterRequireDetail: The science observer enters required details for the observing program
ClickcreateObserve: The science observer finalizes the program by clicking the "Create Observing Program" button
[*] --> NavtoPage
NavtoPage --> PresentList
PresentList -->  Novalidate: Is validated plan found?
SelectValidatePlan --> LoadSelectPlan
Novalidate --> SelectValidatePlan : Yes
Novalidate --> Error : No
LoadSelectPlan --> EnterRequireDetail
EnterRequireDetail --> ClickcreateObserve
ClickcreateObserve --> Missre : missing or invalid detail?
Missre --> UpdateStatus: No
Missre --> prompt: Yes

UpdateStatus: The system updates the validation status of the observing program
UpdateStatus --> ConfirmCreate
prompt --> EnterRequireDetail



Error --> [*]

ConfirmCreate: The system confirms the creation of the observing program
ConfirmAndUpdate: The system updates the system records
ConfirmCreate --> Errors: Is an error during the creation process?
Errors --> ConfirmAndUpdate: No
Errors --> NoConfirm: Yes

NoConfirm --> EndErrors
ConfirmAndUpdate --> EndErrors

EndErrors --> [*]

```
---
### Sequence Diagram
```mermaid
sequenceDiagram
    actor SO as ScienceObserver
    participant OCS as OCS
    participant SP as SciencePlan
    participant OP as ObservingProgram

    SO->>OCS: selectMenu('Create Observing Program') 
    OCS->>OCS: getAllSciencePlans()

    loop [for all science plans]
    OCS->>SP: getStatus() for each SciencePlan
    SP-->>OCS: science plan in VALIDATED status
    end
    
    alt no validated SciencePlans
        OCS-->>SO: "No validated science plans found."
    else validated SciencePlans exist
        OCS-->>SO: list of validated SciencePlans
        SO->>OCS: select SciencePlan (planId)
        OCS->>OCS: getSciencePlanByNo(planId)
        OCS-->>SO: SciencePlan sp

        loop [until details are valid]
        SO->>OCS: createObservingProgram(sp, opticsPrimary, fStop,<br/>opticsSecondaryRMS, scienceFoldMirrorDegree,<br/>scienceFoldMirrorType, moduleContent,<br/>calibrationUnit, lightType, telePositionPair, SO)
        OCS->>OCS: checkObservingDetail()
        alt details are missing
        OCS->>SO: Error: Please enter the nessesary information before proceeding
        end
        end

        OCS->>OP: «create» ObservingProgram(geminiLocation,<br/>opticsPrimary, fStop,<br/>opticsSecondaryRMS,<br/>scienceFoldMirrorDegree,<br/>moduleContent)
        OP-->>OCS: opInstance

        alt creation fails
            OCS-->>SO: "Error creating observing program"
        else creation succeeds
            OCS->>SP: setStatus(STATUS.RUNNING)
            SP-->>OCS: status updated
            OCS-->>SO: "Observing program created" + program summary
        end
    end

```
    


    
