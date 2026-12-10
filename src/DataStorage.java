import java.io.*;

public class DataStorage {

    public static final String FILE_NAME = "budget_data.txt";

    // writes the whole budget to the file, replacing the old one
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
            System.out.println("Could not save data. " + e.getMessage());
        }
    }

    // returns the saved budget, or null if the file is missing or broken
    public static Budget loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return null;
        }

        Budget budget = new Budget();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            // skip the title line, then read the total
            br.readLine();

            String line = br.readLine();
            if (line == null) {
                return null;
            }
            // values are rounded so old save files with tiny math errors load clean
            budget.totalBudget = InputHelper.roundMoney(Double.parseDouble(line.trim()));

            // skip the column titles
            br.readLine();

            for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
                line = br.readLine();
                if (line == null) {
                    return null;
                }
                String[] parts = line.split(",");
                budget.allotted[i] = InputHelper.roundMoney(Double.parseDouble(parts[1].trim()));
                budget.spent[i] = InputHelper.roundMoney(Double.parseDouble(parts[2].trim()));
            }

            return budget;

        } catch (IOException e) {
            System.out.println("Could not read the file. " + e.getMessage());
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
