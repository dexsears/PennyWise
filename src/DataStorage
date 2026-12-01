import java.io.*;

public class DataStorage {

    public static final String FILE_NAME = "budget_data.txt";

    // Writes the whole budget to the file. Replaces the old file every time.
    public static void saveData(Budget budget) {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));

            writer.println("TOTAL BUDGET");
            writer.println(budget.totalBudget);
            writer.println("BUDGET TYPE, ALLOTTED BUDGET, SPENT");

            for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
                writer.println(Budget.CATEGORY_NAMES[i] + ", " + budget.allotted[i] + ", " + budget.spent[i]);
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Could not save data: " + e.getMessage());
        }
    }

    // Reads the file and returns a filled Budget. Returns null if no file or a broken file.
    public static Budget loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return null;
        }

        Budget budget = new Budget();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            br.readLine();                          // Line 1: TOTAL BUDGET (skip)

            String line = br.readLine();            // Line 2: the total budget number
            if (line == null) {
                return null;
            }
            budget.totalBudget = Double.parseDouble(line.trim());

            br.readLine();                          // Line 3: column titles (skip)

            for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
                line = br.readLine();
                if (line == null) {
                    return null;
                }
                String[] parts = line.split(",");
                budget.allotted[i] = Double.parseDouble(parts[1].trim());
                budget.spent[i] = Double.parseDouble(parts[2].trim());
            }

            return budget;

        } catch (IOException e) {
            System.out.println("Could not read the file: " + e.getMessage());
            return null;
        } catch (NumberFormatException e) {
            System.out.println("The save file has a bad number, so it was ignored.");
            return null;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("The save file has a bad line, so it was ignored.");
            return null;
        }
    }

}
