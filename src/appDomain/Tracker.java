package appDomain;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

import implementations.BSTree;
import utilities.Iterator;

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
	 * @throws IOException 
	 * @throws FileNotFoundException 
	 * @throws ClassNotFoundException 
	 */
	public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {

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
		logReader(inputFile);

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
	
	public static void logReader(String filePath) throws FileNotFoundException, IOException, ClassNotFoundException {
		
		
//			loads the repository file
			if (new File ("repository.ser").exists()) {
			try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("repository.ser"))) {
				tree = (BSTree) ois.readObject(); 
				data = (HashMap<String, LinkedHashMap<String, ArrayList<Integer>>>) ois.readObject();
				System.out.println(data);
			}
			
		}
			
		
		
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String fileName = new File(filePath).getName();
			String line;
			int linenumber = 0;
			while((line = reader.readLine()) != null) {
				linenumber++;
				
				String errorCode = (line.trim().split(" ")[0]);
				tree.add(errorCode);
				data.computeIfAbsent(errorCode, t -> new LinkedHashMap<>()).computeIfAbsent(fileName, t -> new ArrayList<>()).add(linenumber);
				
			}
//			System.out.println(data);
//			Iterator it = tree.inorderIterator();
//			while (it.hasNext()) {
//			    System.out.println(it.next());
//			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//		saves to repository.ser
		try (ObjectOutputStream oos  = new ObjectOutputStream(new FileOutputStream("repository.ser"))) {
			oos .writeObject(tree);
			oos .writeObject(data);
	    } catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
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
