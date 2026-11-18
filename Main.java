import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main {

	public static void main(String[] args) throws FileNotFoundException {

		Scanner in = new Scanner(System.in);

		System.out.print("Please input the file pathname: ");
		String filepathname = in.nextLine();
		
		Scanner inFile = new Scanner(new File(filepathname));
		
		//The first command in the file must be to set the system date 
		//(eg. "startNewDay|01-Jan-2025"); and it cannot be undone
		String cmdLine1 = inFile.nextLine();
		String[] cmdLine1Parts = cmdLine1.split("\\|");
		System.out.println("\n> "+cmdLine1);
		SystemDate.createTheInstance(cmdLine1Parts[1]);
		
		while (inFile.hasNext())		
		{
			String cmdLine = inFile.nextLine().trim();
			
			//Blank lines exist in data file as separators.  Skip them.
			if (cmdLine.equals("")) continue;  

			System.out.println("\n> "+cmdLine);

			String[] cmdParts = cmdLine.split("\\|"); 
			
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

			if (cmdParts[0].equals("undo"))
				RecordedCommand.undoOneCommand();

			if (cmdParts[0].equals("redo"))
				RecordedCommand.redoOneCommand();
		}
		inFile.close();
			
		in.close();
	}
}