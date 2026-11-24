import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main {

	public static void main(String[] args) throws FileNotFoundException {

		Scanner in = new Scanner(System.in);

		System.out.print("Please input the file pathname: ");
		String filepathname = in.nextLine();

		Scanner inFile = new Scanner(new File(filepathname));

		String cmdLine1 = inFile.nextLine();
		String[] cmdLine1Parts = cmdLine1.split("\\|");
		System.out.println("\n> " + cmdLine1);
		SystemDate.createTheInstance(cmdLine1Parts[1]);
		while (inFile.hasNext()) {
			String cmdLine = inFile.nextLine().trim();
			if (cmdLine.equals(""))
				continue;

			System.out.println("\n> " + cmdLine);
			String[] cmdParts = cmdLine.split("\\|");

			try {
				if (cmdParts[0].equals("hire"))
					(new CmdHire()).execute(cmdParts);

				if (cmdParts[0].equals("listEmployees"))
					(new CmdListEmployees()).execute(cmdParts);

				if (cmdParts[0].equals("setupTeam"))
					(new CmdSetupTeam()).execute(cmdParts);

				if (cmdParts[0].equals("startNewDay"))
					(new CmdstartNewDay()).execute(cmdParts);

				if (cmdParts[0].equals("listTeams"))
					(new CmdListTeams()).execute(cmdParts);

				if (cmdParts[0].equals("createProject"))
					(new CmdCreateProject()).execute(cmdParts);

				if (cmdParts[0].equals("listProjects"))
					(new CmdListProject()).execute(cmdParts);

				if (cmdParts[0].equals("assign"))
					(new CmdAssign()).execute(cmdParts);

				if (cmdParts[0].equals("takeLeave"))
					(new CmdTakeLeave()).execute(cmdParts);

				if (cmdParts[0].equals("listLeaves"))
					(new CmdListLeaves()).execute(cmdParts);

				if (cmdParts[0].equals("joinTeam"))
					(new CmdJoinTeam()).execute(cmdParts);

				if (cmdParts[0].equals("listTeamMembers"))
					(new CmdListTeamMembers()).execute(cmdParts);

				if (cmdParts[0].equals("suggestProjectTeam"))
					(new CmdSuggestProjectTeam()).execute(cmdParts);

				if (cmdParts[0].equals("undo"))
					RecordedCommand.undoOneCommand();

				if (cmdParts[0].equals("redo"))
					RecordedCommand.redoOneCommand();
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println("Insufficient command arguments!");
			} catch (ExEmployeeExsit | ExTeamExsit | ExEmployeeAssigned | ExProjectExsit
					| ExInvalidInput | ExNotFound | ExLeaveInFinalStage e) {
				System.out.println(e.getMessage());
			}

		}
		in.close();
		inFile.close();
	}
}