# Hospital Management System

A console-based Hospital Management System built in Java, designed to
demonstrate practical implementation of core data structures within a
real-world scenario.

## Overview

This project simulates a simplified hospital patient management workflow.
It combines multiple data structures in a single system to manage patient
records, prioritize care through a waiting queue, and support operation
history tracking via an undo feature.

## Features

- Add, update, delete, and search for patients
- Display all registered patients
- Waiting queue management (enqueue / dequeue patients by priority order)
- Undo last performed action
- Binary Search Tree traversal (Inorder and Preorder) for patient records
- Generate a summary report (priority breakdown, total counts)
- Sort patients alphabetically by name

## Data Structures Used

| Structure           | Purpose                                           |
|----------------------|---------------------------------------------------|
| ArrayList            | Stores all patient records                        |
| Queue (LinkedList)   | Manages the patient waiting list (FIFO)            |
| Stack                | Tracks and undoes the last performed action        |
| Binary Search Tree   | Enables fast search and ordered traversal by ID     |

## Project Structure

```
HospitalSystem.java   -> Main class, menu logic, and core operations
Patient.java          -> Patient entity (model class)
PatientTree.java       -> Binary Search Tree implementation
UndoStack.java         -> Stack-based undo functionality
WaitingQueue.java       -> Queue-based waiting list management
```

## How to Run

1. Clone the repository:
   ```
   git clone https://github.com/hazem-codes/hospital-management-system.git
   cd hospital-management-system
   ```
2. Compile the project:
   ```
   javac *.java
   ```
3. Run the program:
   ```
   java HospitalSystem
   ```

## Sample Menu

```
==========================================
   Hospital Management System
==========================================
------------------------------------------
 1.  Add patient
 2.  Delete patient
 3.  Update patient
 4.  Search patient by ID
 5.  Display all patients
 6.  Enqueue patient to waiting list
 7.  Dequeue (call next patient)
 8.  Undo last action
 9.  Tree traversal - Inorder
 10. Tree traversal - Preorder
 11. Count patients
 12. Generate report
 13. Sort patients by name
 0.  Exit
------------------------------------------
```

## What I Learned

This project helped me apply data structures beyond theory, understanding
how a Queue, Stack, and Binary Search Tree can work together within a
single, practical system. It also reinforced good software design
practices such as separating concerns across classes (model, logic, and
data structures) instead of writing everything in a single file.

## Author

Hazem AlAbo Hosean
[LinkedIn](https://www.linkedin.com/in/hazem-alabohosean/) |
[GitHub](https://github.com/hazem-codes)
