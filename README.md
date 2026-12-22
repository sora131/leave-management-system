# CS2312 – Employee Leave Management System

A console-based **Java** application developed for **CS2312** (Object-Oriented Programming) at **City University of Hong Kong**.

The program simulates a small company: employees are hired into the company, organised into teams, and assigned to projects. Employees can take leave, and the system tracks leave records, team membership and project assignments across simulated dates. It reads a script of commands from a text file and prints the result of each command.

## Features

- **Employees** – hire employees, track leave entitlements and recorded leaves
- **Teams** – create teams with a designated leader, add members to teams, list teams and team members
- **Projects** – create projects, assign a team to a project, list projects, suggest a suitable team for a project
- **Leave management** – employees take leave on a date; leave requests can be approved / rejected (with the final stage preventing further changes)
- **Date simulation** – `startNewDay` advances the system date
- **Undo / Redo** – all modifying commands are undoable and redoable
- **Error handling** – custom exceptions report user-friendly errors for invalid input

## Commands

| Command | Example |
|---|---|
| `startNewDay` | `startNewDay\|20-Feb-2026` |
| `hire` | `hire\|Angel\|14` |
| `listEmployees` | `listEmployees` |
| `setupTeam` | `setupTeam\|X Troop\|Angel` |
| `joinTeam` | `joinTeam\|Brian\|X Troop` |
| `listTeams` | `listTeams` |
| `listTeamMembers` | `listTeamMembers\|X Troop` |
| `createProject` | `createProject\|ProjA\|10\|20` |
| `assign` | `assign\|ProjA\|X Troop` |
| `listProjects` | `listProjects` |
| `suggestProjectTeam` | `suggestProjectTeam\|ProjA` |
| `takeLeave` | `takeLeave\|Angel\|21-Feb-2026\|22-Feb-2026` |
| `listLeaves` | `listLeaves` |
| `undo` / `redo` | `undo` |

Command arguments are separated by `|`.

## Project Structure

```
.
├── Main.java                  # Entry point – reads a command script and dispatches commands
├── Company.java               # Singleton holding the company state (employees, teams, projects)
├── Employee.java              # Employee entity (leaves, team membership, entitlement)
├── Team.java                  # Team entity (leader, members)
├── Project.java               # Project entity (assigned team)
├── Leave.java                 # Leave request / record
├── Day.java / SystemDate.java # Simulated calendar date
├── Command.java               # Command interface
├── RecordedCommand.java       # Abstract undoable command with undo/redo stacks
├── Cmd*.java                  # One command class per user command
├── Ex*.java                   # Custom exceptions
└── *.txt                      # Sample input scripts used for testing (phases 1–3)
```

## Design Highlights

- **Command pattern** – every user action is encapsulated as a `Cmd*` class implementing `Command`.
- **Undoable commands** – `RecordedCommand` subclasses store the state needed to undo and redo themselves; `Main` maintains undo/redo stacks.
- **Singleton** – `Company.getInstance()` provides global access to the company state.
- **Custom exceptions** – e.g. `ExEmployeeExsit`, `ExTeamExsit`, `ExInvalidInput`, `ExNotFound`, `ExLeaveInFinalStage`, keeping error handling readable.
- **Single responsibility** – entities (`Employee`, `Team`, `Project`, `Leave`) hold state and behaviour, while command classes handle input parsing and orchestration.

## How to Run

Requires **Java 8+** (`javac` and `java` on your `PATH`).

```bash
# Compile
javac *.java

# Run – the program will prompt for a script file path
java Main
# Please input the file pathname: 1a.txt
```

The bundled `*.txt` files are sample scripts (e.g. `1a.txt`, `2a.txt`, `3a.txt`) demonstrating the various phases of the assignment.

## Notes

This project was completed as a university course assignment (CS2312) for educational purposes.
