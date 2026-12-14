package appDomain;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

import implementations.BSTree;

/**
 * Main class for the Tracker program.
 * Run with: java -jar Tracker.jar &lt;input.txt&gt; -pf/-pl/-po [-f&lt;output.txt&gt;]
 */
public class Tracker {

	/** All the unique error codes. */
	private static BSTree tree = new BSTree();

	/** error code -> (file name -> line numbers) */
	private static HashMap<String, LinkedHashMap<String, ArrayList<Integer>>> data = new HashMap<>();

	/**
	 * Checks the arguments, processes the file and prints the report.
	 *
	 * @param args input file, -pf/-pl/-po, and optional -f&lt;output.txt&gt;
	 */
	public static void main(String[] args) {

		if (args.length < 2 || args.length > 3) {
			showError("Wrong number of arguments.");
			return;
		}

		String inputFile = args[0];
		String option = args[1].toLowerCase();

		if (!option.equals("-pf") && !option.equals("-pl") && !option.equals("-po")) {
			showError("Unknown option " + args[1]);
			return;
		}

		String outputFile = null;
		if (args.length == 3) {
			if (!args[2].toLowerCase().startsWith("-f") || args[2].length() == 2) {
				showError("Output file must be like -freport.txt");
				return;
			}
			outputFile = args[2].substring(2); // remove the -f
		}

		// TODO: load repository.ser if it exists
		// TODO: read inputFile and add the codes to tree and data
		// TODO: save tree and data to repository.ser

		if (outputFile == null) {
			ReportPrinter.printReport(tree, data, option, System.out);
		} else {
			try (PrintStream out = new PrintStream(outputFile)) {
				ReportPrinter.printReport(tree, data, option, out);
				System.out.println("Report saved to " + outputFile);
			} catch (FileNotFoundException e) {
				System.out.println("Could not create " + outputFile);
			}
		}
	}

	/**
	 * Shows an error and how to run the program.
	 *
	 * @param message what went wrong
	 */
	private static void showError(String message) {
		System.out.println("Error: " + message);
		System.out.println("Usage: java -jar Tracker.jar <input.txt> -pf/-pl/-po [-f<output.txt>]");
	}
}
