# TaskScheduler

## Project Overview
TaskScheduler is a Java Maven project that schedules tasks to execute after a specified delay. It uses Java's ScheduledExecutorService to manage scheduled task execution.

## Technologies Used
- Java 8
- Maven
- JUnit 5
- Eclipse IDE

## Project Structure
```text
TaskScheduler/
├── src/
│   ├── main/java/com/example/scheduler/
│   │   ├── Main.java
│   │   └── Scheduler.java
│   └── test/java/com/example/
│       └── SchedulerTest.java
├── pom.xml
├── README.md
└── .gitignore
```

## Features
- Schedule tasks with a specified delay.
- Reject negative delay values.
- Execute scheduled tasks sequentially.
- Test delayed execution using JUnit 5.
- Test that concurrent submissions do not overlap.
- Test invalid delay handling.

## How to Run
1. Import the project into Eclipse as an Existing Maven Project.
2. Right-click the project and select Maven → Update Project.
3. Run `Main.java` as a Java Application.
4. To run tests, right-click `SchedulerTest.java` and select Run As → JUnit Test.

## Run Tests Using Maven
Execute the following command in the project directory:

```bash
mvn clean test
```

## Purpose
This project demonstrates task scheduling, delayed execution, sequential task processing, and automated testing with JUnit 5.
