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
    
    



    


    
