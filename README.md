# Student Grade Tracker

A console-based Java program that records student names and scores and displays a summary.

## Requirements

Java JDK 11 or later.

## Run

Open a terminal in this folder and run:

```text
javac StudentGradeTracker.java
java StudentGradeTracker
```

Choose 1 to add a student, 2 to show the report, and 3 to exit. Scores must be between 0 and 100. Data stays in memory during the current run.

## Example test

Add Alex with 80 and Sam with 90. The report should show an average of 85, a highest score of 90, and a lowest score of 80.

## How it works

The Student class stores a name and score. An ArrayList holds students. The report method loops through the list to calculate the total, highest, and lowest scores.
