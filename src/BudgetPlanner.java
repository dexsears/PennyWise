public class BudgetPlanner {

    public static void main(String[] args) {
        Budget budget = DataStorage.loadData();
        if (budget == null) {
            budget = new Budget();
        }

        boolean running = true;
        while (running) {
            InputHelper.showMenu();
            int choice = InputHelper.readChoice("choose an option", 1, 5);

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

            DataStorage.saveData(budget);
        }
        System.out.println();
        System.out.println("all saved, bye!");
    }

    static void setupBudget(Budget budget) {
        InputHelper.printTitle("set up new budget");
        budget.totalBudget = InputHelper.readNumber("total budget");

        double remaining = budget.totalBudget;

        for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
            System.out.println();
            System.out.printf("[%d/%d] %s%n", i + 1, Budget.CATEGORY_NAMES.length, Budget.CATEGORY_NAMES[i]);
            System.out.printf("left to give out  %,.2f%n", remaining);
            double amount = InputHelper.readNumber("amount");

            while (amount > remaining) {
                System.out.println("  thats more than whats left, try again");
                amount = InputHelper.readNumber("amount");
            }

            budget.allotted[i] = amount;
            budget.spent[i] = 0;
            remaining = remaining - amount;
        }

        System.out.println();
        System.out.println("budget set up");
        InputHelper.showSummary(budget);
    }

    static void editCategory(Budget budget) {
        if (budget.totalBudget == 0) {
            System.out.println("set up a budget first.");
            return;
        }

        InputHelper.printTitle("edit a category");
        InputHelper.showCategoryList(budget);

        int pick = InputHelper.readChoice("which category", 1, Budget.CATEGORY_NAMES.length) - 1;
        double maxAllowed = budget.allotted[pick] + budget.remainingToAllot();

        System.out.println();
        System.out.println(Budget.CATEGORY_NAMES[pick]);
        System.out.printf("you can set it from %,.2f to %,.2f%n", budget.spent[pick], maxAllowed);

        double amount = InputHelper.readNumber("new amount");
        while (amount > maxAllowed || amount < budget.spent[pick]) {
            if (amount > maxAllowed) {
                System.out.printf("  too high, the most you can give is %,.2f%n", maxAllowed);
            } else {
                System.out.printf("  too low, you already spent %,.2f here%n", budget.spent[pick]);
            }
            amount = InputHelper.readNumber("new amount");
        }

        budget.allotted[pick] = amount;
        System.out.println();
        System.out.println("category updated.");
    }
}
