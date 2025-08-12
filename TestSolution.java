import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class TestSolution {

    /**
     * Combines two CSV files based on the matching ID in the first column.
     * This method reads the second file into a Map for efficient lookups,
     * then iterates through the first file, combining and writing matching rows
     * to the output file.
     *
     * @param csv1Path       Path to the first CSV file.
     * @param csv2Path       Path to the second CSV file.
     * @param outputFilePath Path for the resulting combined output file.
     */
    public void combineFiles(String csv1Path, String csv2Path, String outputFilePath) {
        Map<String, String> csv2DataMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csv2Path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length > 1) {
                    csv2DataMap.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file " + csv2Path);
            e.printStackTrace();
            return;
        }

        try (BufferedReader br1 = new BufferedReader(new FileReader(csv1Path));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {

            String line1;
            while ((line1 = br1.readLine()) != null) {
                String id = line1.split(",", 2)[0];

                if (csv2DataMap.containsKey(id)) {
                    String line2Data = csv2DataMap.get(id);
                    String combinedLine = line1 + "," + line2Data;
                    writer.write(combinedLine);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Error processing files or writing to output.");
            e.printStackTrace();
        }

        System.out.println("File combination complete. Output written to " + outputFilePath);
    }

    /**
     * The main method to run the solution.
     */
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java TestSolution <path_to_csv1> <path_to_csv2> <output_file_path>");
            return;
        }

        String csv1 = args[0];
        String csv2 = args[1];
        String outputFile = args[2];

        TestSolution solution = new TestSolution();
        solution.combineFiles(csv1, csv2, outputFile);
    }
}