// BudgetPlanner.java - main class (Member 1)
// This file assumes the other files already exist.
//   Budget.totalBudget, Budget.allotted[], Budget.spent[], Budget.CATEGORY_NAMES
//   InputHelper.readNumber(String prompt) and InputHelper.readChoice(String prompt, int min, int max)
//   DataStorage.saveData(Budget) and DataStorage.loadData()
//   ExpenseTracker.recordExpense(Budget)

public class BudgetPlanner {

    public static void main(String[] args) {
        // Try to load saved data. If nothing was saved yet, start fresh.
        Budget budget = DataStorage.loadData();
        if (budget == null) {
            budget = new Budget();
        }

        boolean running = true;
        while (running) {
            printMenu();
            int choice = InputHelper.readChoice("Choose an option", 1, 5);

            if (choice == 1) {
                setupBudget(budget);
            } else if (choice == 2) {
                showSummary(budget);
            } else if (choice == 3) {
                editCategory(budget);
            } else if (choice == 4) {
                ExpenseTracker.recordExpense(budget);
            } else {
                running = false;
            }

            // Save after every action so nothing gets lost.
            DataStorage.saveData(budget);
        }
        System.out.println("Your data is saved. Goodbye!");
    }

    static void printMenu() {
        System.out.println();
        System.out.println("===== PENNYWISE =====");
        System.out.println("1. Set up budget");
        System.out.println("2. View summary");
        System.out.println("3. Edit a category");
        System.out.println("4. Record an expense");
        System.out.println("5. Exit");
    }

    // TODO 1 - ask for the total budget, then ask how much goes to each category.
    static void setupBudget(Budget budget) {
        budget.totalBudget = InputHelper.readNumber("Enter your total budget");

        // "remaining" is the money that has not been given to a category yet.
        double remaining = budget.totalBudget;

        for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
            System.out.printf("Money left to give out - %.2f%n", remaining);
            double amount = InputHelper.readNumber("How much for " + Budget.CATEGORY_NAMES[i]);

            // Keep asking until the amount fits in what is left.
            while (amount > remaining) {
                System.out.println("That is more than what is left. Try again.");
                amount = InputHelper.readNumber("How much for " + Budget.CATEGORY_NAMES[i]);
            }

            budget.allotted[i] = amount;
            budget.spent[i] = 0; // a new setup starts with nothing spent
            remaining = remaining - amount;
        }
        System.out.println("Budget set up.");
    }

    static void showSummary(Budget budget) {
        System.out.printf("%-25s %10s %10s %10s%n", "Category", "Allotted", "Spent", "Left");
        for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
            double left = budget.allotted[i] - budget.spent[i];
            System.out.printf("%-25s %10.2f %10.2f %10.2f%n",
                    Budget.CATEGORY_NAMES[i], budget.allotted[i], budget.spent[i], left);
        }
        System.out.printf("Total budget %.2f, allotted %.2f, spent %.2f%n",
                budget.totalBudget, totalAllotted(budget), totalSpent(budget));
    }

    // TODO 2 - let the student change the amount for one category.
    static void editCategory(Budget budget) {
        for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
            System.out.printf("%d. %s (allotted %.2f)%n", i + 1, Budget.CATEGORY_NAMES[i], budget.allotted[i]);
        }

        // The menu starts at 1 but arrays start at 0, so subtract 1.
        int pick = InputHelper.readChoice("Which category", 1, Budget.CATEGORY_NAMES.length) - 1;

        // The most this category can get is the total budget minus what the other categories hold.
        double others = totalAllotted(budget) - budget.allotted[pick];
        double maxAllowed = budget.totalBudget - others;

        double amount = InputHelper.readNumber("New amount for " + Budget.CATEGORY_NAMES[pick]);
        while (amount > maxAllowed || amount < budget.spent[pick]) {
            if (amount > maxAllowed) {
                System.out.printf("Too high. The most you can give is %.2f%n", maxAllowed);
            } else {
                System.out.printf("Too low. You already spent %.2f here%n", budget.spent[pick]);
            }
            amount = InputHelper.readNumber("New amount for " + Budget.CATEGORY_NAMES[pick]);
        }

        budget.allotted[pick] = amount;
        System.out.println("Category updated.");
    }

    static double totalAllotted(Budget budget) {
        double sum = 0;
        for (int i = 0; i < budget.allotted.length; i++) {
            sum = sum + budget.allotted[i];
        }
        return sum;
    }

    static double totalSpent(Budget budget) {
        double sum = 0;
        for (int i = 0; i < budget.spent.length; i++) {
            sum = sum + budget.spent[i];
        }
        return sum;
    }
}
