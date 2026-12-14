package appDomain;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

import implementations.BSTree;
import utilities.Iterator;

/**
 * Prints the error code report (-pf, -pl or -po).
 */
public class ReportPrinter {

	/**
	 * Prints every error code in the order that matches the option.
	 *
	 * @param tree   tree with the error codes
	 * @param data   error code -> (file name -> line numbers)
	 * @param option -pf, -pl or -po
	 * @param out    the screen or a file
	 */
	public static void printReport(BSTree tree,
			HashMap<String, LinkedHashMap<String, ArrayList<Integer>>> data,
			String option, PrintStream out) {

		// pick the order
		Iterator it;
		if (option.equals("-pf")) {
			it = tree.inorderIterator();
		} else if (option.equals("-pl")) {
			it = tree.preorderIterator();
		} else {
			it = tree.postorderIterator();
		}

		while (it.hasNext()) {
			String code = it.next();
			LinkedHashMap<String, ArrayList<Integer>> files = data.get(code);
			String line = code + " -> ";

			if (option.equals("-pf")) {
				line += files.keySet();   // just the file names
			} else {
				int count = 0;
				for (String fileName : files.keySet()) {
					ArrayList<Integer> lines = files.get(fileName);
					line += "[" + fileName + ": " + joinNumbers(lines) + "] ";
					count += lines.size();
				}
				if (option.equals("-po")) {
					line += "(Frequency: " + count + ")";
				}
			}
			out.println(line.trim());
		}
	}

	/**
	 * Turns a list like [2, 10] into "2, 10".
	 *
	 * @param numbers the line numbers
	 * @return the numbers with commas between them
	 */
	private static String joinNumbers(ArrayList<Integer> numbers) {
		String text = "";
		for (int i = 0; i < numbers.size(); i++) {
			if (i > 0) {
				text += ", ";
			}
			text += numbers.get(i);
		}
		return text;
	}
}
