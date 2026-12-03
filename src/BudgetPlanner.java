public class BudgetPlanner {

    public static void main(String[] args) {
        // Try to load saved data. If nothing was saved yet, start fresh.
        Budget budget = DataStorage.loadData();
        if (budget == null) {
            budget = new Budget();
        }

        boolean running = true;
        while (running) {
            InputHelper.showMenu();
            int choice = InputHelper.readChoice("Choose an option", 1, 5);

            if (choice == 1) {
                setupBudget(budget);
            } else if (choice == 2) {
                InputHelper.showSummary(budget);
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

    // TODO 2 - let the student change the amount for one category.
    static void editCategory(Budget budget) {
        if (budget.totalBudget == 0) {
            System.out.println("Set up a budget first.");
            return;
        }

        for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
            System.out.printf("%d. %s (allotted %.2f)%n", i + 1, Budget.CATEGORY_NAMES[i], budget.allotted[i]);
        }

        // The menu starts at 1 but arrays start at 0, so subtract 1.
        int pick = InputHelper.readChoice("Which category", 1, Budget.CATEGORY_NAMES.length) - 1;

        // The most this category can get is what it has now plus the money not given out yet.
        double maxAllowed = budget.allotted[pick] + budget.remainingToAllot();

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
}
