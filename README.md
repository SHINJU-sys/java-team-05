# Team 5 University Enrollment and Section Switching 

A University Enrollment and Section Switching System that manages student enrollment, section switching, schedule validation, and parallel simulations. 

# TEAM ROLES
CAMILO: src/model (Student, PartTimeStudent, RegularStudent, Enrollment and EnrollmentStatus) 

QUERUBIN: src/service (Enrollment rules, section switching, validation, exceptions, reports, and simulations.) 

BILONOAC: src/ui (MainFrame, EnrollmentPanel, SchedulePanel, ReportPanel, and SimulationPanel)

# PROJECT STRUCTURE 

University-Enrollment-and-Section-Switching/
## PROJECT STRUCTURE

```text
University-Enrollment-and-Section-Switching/
├── src/
│   ├── model/
│   │   ├── Student.java
│   │   ├── RegularStudent.java
│   │   ├── PartTimeStudent.java
│   │   ├── Enrollment.java
│   │   └── EnrollmentStatus.java
│   ├── service/
│   │   ├── EnrollmentOperations.java
│   │   ├── EnrollmentService.java
│   │   ├── InputValidator.java
│   │   ├── UtilizationReport.java
│   │   ├── SimulationRunner.java
│   │   ├── SimulationResult.java
│   │   ├── SimulationStats.java
│   │   ├── WorkerLogic.java
│   │   ├── ThreadWorker.java
│   │   ├── RunnableWorker.java
│   │   ├── EnrollmentException.java
│   │   ├── DuplicateSubjectException.java
│   │   ├── InvalidInputException.java
│   │   ├── LoadLimitException.java
│   │   ├── NotEnrolledException.java
│   │   ├── ScheduleConflictException.java
│   │   ├── SectionFullException.java
│   │   └── StudentNotFoundException.java
│   └── ui/
│       ├── App.java
│       ├── MainFrame.java
│       ├── EnrollmentPanel.java
│       ├── SchedulePanel.java
│       ├── ReportPanel.java
│       └── SimulationPanel.java
├── screenshots/
│   └── (GUI screenshots)
├── README.md
└── .gitignore
```