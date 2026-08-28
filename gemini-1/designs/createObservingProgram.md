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
