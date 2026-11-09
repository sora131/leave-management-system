import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.print("Please input the file pathname: ");
        String path = console.nextLine();
        Company company = Company.getInstance();
        Deque<Command> undoStack = new ArrayDeque<>();
        Deque<Command> redoStack = new ArrayDeque<>();
 
        try (Scanner input = new Scanner(new File(path))) {
            while (input.hasNextLine()) {
                String line = input.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
 
                System.out.println("\n> " + line);
                String[] parts = line.split("\\|", -1);
                switch (parts[0]) {
                    case "startNewDay":
                        if (SystemDate.getInstance() == null) {
                            SystemDate.createTheInstance(parts[1]);
                        } else {
                            Command dateCommand = new ChangeDateCommand(parts[1]);
                            dateCommand.execute();
                            undoStack.push(dateCommand);
                            redoStack.clear();
                            System.out.println("Done.");
                        }
                        break;
                    case "hire": {
                        int annualLeaves = parts.length > 2 ? Integer.parseInt(parts[2]) : 0;
                        Command command = new HireCommand(company, parts[1], annualLeaves);
                        command.execute();
                        undoStack.push(command);
                        redoStack.clear();
                        System.out.println("Done.");
                        break;
                    }
                    case "listEmployees":
                        company.listEmployees();
                        break;
                    case "setupTeam": {
                        Command command = new SetupTeamCommand(company, parts[1], parts[2]);
                        command.execute();
                        undoStack.push(command);
                        redoStack.clear();
                        System.out.println("Done.");
                        break;
                    }
                    case "listTeams":
                        company.listTeams();
                        break;
                    case "undo":
                        if (undoStack.isEmpty()) {
                            System.out.println("Nothing to undo.");
                        } else {
                            Command command = undoStack.pop();
                            command.undo();
                            redoStack.push(command);
                        }
                        break;
                    case "redo":
                        if (redoStack.isEmpty()) {
                            System.out.println("Nothing to redo.");
                        } else {
                            Command command = redoStack.pop();
                            command.execute();
                            undoStack.push(command);
                        }
                        break;
                    default:
                        System.out.println("Unknown command.");
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + path);
        }
        console.close();
    }
}
