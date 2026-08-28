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
state x1 <<choice>>
state x2 <<choice>>
state x3 <<choice>>
state x4 <<choice>>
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
Missing --> x1
Connectchoice --> x3
x3-->noRequire: connection successful
x3 --> Intererror: connection lost

x1 --> checkInput: Fill in all require field.
x1 --> Require: Missing require fill
checkInput --> x2
x2 --> Connectchoice : valid all inputs
x2 --> inputNotCompatible : invalid input type


inputNotCompatible --> [*]
Intererror --> [*]
noRequire --> [*]
SaveDraftSuccess --> [*]

Require --> DraftChoice
DraftChoice --> x4
x4 --> SaveDraftSuccess: Yes
x4 --> fillInDetail: No


```
---
```mermaid
---
title: Validate detail
---
stateDiagram

state x1 <<choice>>
state x2 <<choice>>
state x3 <<choice>>
state x4 <<choice>>
state x5 <<choice>>
state x6 <<choice>>
fixFunding: System display "Funding amount must be a positive numerical value."
fixDate: System display "Start date cannot be after the end date".
fixDate2: System display "Selected date range conflicts with another scheduled plan for this telescope".
fixTele: System display "Telescope is not existed"
fixStar: System display "Selected target not found in the star catalogue. Please choose a valid target."

valiName: System validate plan name
fixPlanName: System display "Please use a different plan name."
editName: Astronomer edit plan name
editFunding: Astronomer edit funding field
editDate: Astronomer edit date
editTele: Astronomer edit telescope
editStar: Astronomer edit star list
valiFunding: System validate funding field
valiDate: System validate date
valiTele: System validate telescope location
valiStar: System validate targeted star

state "Name Validation" as NameGroup {
    [*] --> valiName
    valiName --> x1
    x1 --> fixPlanName : Plan name was already existed
    fixPlanName --> editName
    editName --> valiName
}
x1 --> valiFunding: Plan name is valid

state "Funding Validation" as FundingGroup {
    valiFunding --> x2
    x2 --> fixFunding : non-numeric or negative value
    fixFunding --> editFunding
    editFunding --> valiFunding
}
x2 --> valiDate: Funding is valid

state "Date Validation" as DateGroup {
    valiDate --> x3
    x3 --> x4: invalid date
    x4 --> fixDate : start date after end date
    x4 --> fixDate2 : selected period overlaps
    fixDate --> editDate
    fixDate2 --> editDate
    editDate --> valiDate
}
x3 --> valiTele: Dates are valid

state "Telescope Validation" as TeleGroup {
    valiTele --> x5
    x5 --> fixTele : Telescope does not existed. Should be Hawaii or Chile only
    fixTele --> editTele
    editTele --> valiTele
}
x5 --> valiStar: Telescope is valid

state "Star Validation" as StarGroup {
    valiStar --> x6
    x6 --> fixStar : Star(s) is not in the list.
    fixStar --> editStar
    editStar --> valiStar
}
x6 --> [*] : Star(s) is valid
```
---
```mermaid
---
title: Validate Data Processing requirement (file validatation)
---
stateDiagram
direction TB
state x1 <<choice>>
state x2 <<choice>>
state x3 <<choice>>
state x4 <<choice>>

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


vaFileType --> x1
x1 --> vaFileQua: valid file type
x1 --> dis1: invalid file type
vaFileQua --> x2
x2 --> vaColor: valid file quality
vaColor --> x3
x3 --> checkColor: valid color type


checkColor --> x4
x4 --> vaCM: [Color]
x4 --> vaBWM: [B&W]
vaCM --> [*]
vaBWM --> [*]



dis1 --> fixFileT
fixFileT --> vaFileType

x2 --> dis2: invalid file quality
dis2 --> fixFileQua
fixFileQua --> vaFileQua

x3 --> dis3: invalid color type
dis3 --> fixColorT
fixColorT --> vaColor


```
---
```mermaid
---
title: Validate Data Processing requirement (Color mode parameter validation) <Sub-activity>
---
stateDiagram-v2
state x1 <<choice>>
state x2 <<choice>>
state x3 <<choice>>
state x4 <<choice>>
state x5 <<choice>>
state x6 <<choice>>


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
vaCon1 --> x1
x1 --> vaBright: valid contrast value
vaBright --> x2
x2 --> vaSat: valid brightness value
vaSat --> x3
x3 --> vaEx1: valid saturation value
vaEx1 --> x4
x4 --> vaLu: valid exposure value 
vaLu --> x5
x5 --> vaHue: valid luminance value
vaHue --> x6
x6 --> [*]: valid hue value

x1 --> dis4: invalid contrast value
dis4 --> fixCon1
fixCon1 --> vaCon1

x2 --> dis5: invalid brightness value
dis5 --> fixBright
fixBright --> vaBright

x3 --> dis6: invalid saturation value
dis6 --> fixSat
fixSat --> vaSat

x4 --> dis7: invalid exposure value 
dis7 --> fixEx1
fixEx1 --> vaEx1

x5 --> dis8: invalid luminance value
dis8 --> fixLu
fixLu --> vaLu

x6--> dis9: invalid hue value
dis9 --> fixHue
fixHue --> vaHue
```
---
```mermaid
---
title: Validate Data Processing requirement (BN&W mode parameter validation) <Sub-activity>
---
stateDiagram-v2
state x1 <<choice>>
state x2 <<choice>>
state x3 <<choice>>
state x4 <<choice>>
state x5 <<choice>>
state x6 <<choice>>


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
vaCon2 --> x1
x1 --> vaHigh: valid contrast value
vaHigh --> x2
x2 --> vaEx2: valid highlight value
vaEx2 --> x3
x3 --> vaSha: valid exposure value
vaSha --> x4
x4 --> vaWhite: valid shadow value
vaWhite --> x5
x5 --> vaBlack: valid white value
vaBlack --> x6
x6 --> [*]: valid black value

x1 --> dis10: invalid contrast value
dis10 --> fixCon2
fixCon2 --> vaCon2
x2 --> dis11: invalid highlight value
dis11 --> fixHigh
fixHigh --> vaHigh

x3 --> dis12: invalid exposure value
dis12 --> fixEx2
fixEx2 --> vaEx2

x4 --> dis13: invalid shadow value
dis13 --> fixSha
fixSha --> vaSha
x5 --> dis14: invalid white value
dis14 --> fixWhite
fixWhite --> vaWhite

x6 --> dis15: invalid black value
dis15 --> fixBlack
fixBlack --> vaBlack


```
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
        A->>A: decide save as draft?

        alt Save as draft
            A->>OCS: createSciencePlan(sciencePlan, an)
            OCS->>SP: setStatus(CREATED)
            OCS-->>A: Plan saved as draft (marked incomplete)

        else Do not save as draft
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

