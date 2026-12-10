public class BudgetPlanner {

    public static void main(String[] args) {
        // load saved data, or start fresh if there is none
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

            // save after every action so nothing is lost
            DataStorage.saveData(budget);
        }
        System.out.println();
        System.out.println(InputHelper.bold("Your data is saved. Thanks for using ") + InputHelper.brand("Pennywise") + InputHelper.bold("!"));
    }

    // asks for the total, then how much goes to each category
    static void setupBudget(Budget budget) {
        InputHelper.printTitle("Set Up New Budget");
        budget.totalBudget = InputHelper.readNumber("Total budget");
        while (budget.totalBudget == 0) {
            System.out.println(InputHelper.red("  Total budget must be greater than zero."));
            budget.totalBudget = InputHelper.readNumber("Total budget");
        }

        // money not given to a category yet
        double remaining = budget.totalBudget;

        for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
            System.out.println();
            System.out.println(InputHelper.yellow(String.format("[%d/%d]", i + 1, Budget.CATEGORY_NAMES.length))
                + " " + InputHelper.bold(Budget.CATEGORY_NAMES[i]));
            System.out.println("Money left to give out  " + InputHelper.yellow(String.format("%,.2f", remaining)));
            double amount = InputHelper.readNumber("Amount");

            while (amount > remaining) {
                System.out.println(InputHelper.red("  That is more than what is left. Try again."));
                amount = InputHelper.readNumber("Amount");
            }

            budget.allotted[i] = amount;
            budget.spent[i] = 0;
            remaining = Budget.round(remaining - amount);
        }

        System.out.println();
        System.out.println(InputHelper.bold("Budget set up."));
        InputHelper.showSummary(budget);
    }

    // changes the amount for one category
    static void editCategory(Budget budget) {
        if (budget.totalBudget == 0) {
            System.out.println(InputHelper.red("Set up a budget first."));
            return;
        }

        InputHelper.printTitle("Edit a Category");
        InputHelper.showCategoryList(budget);

        int pick = InputHelper.readChoice("Which category", 1, Budget.CATEGORY_NAMES.length) - 1;

        // a category can grow by the money not given out yet
        double maxAllowed = Budget.round(budget.allotted[pick] + budget.remainingToAllot());

        // no valid amount exists here, so stop instead of looping forever
        if (maxAllowed < budget.spent[pick]) {
            System.out.println();
            System.out.println(InputHelper.red("You have already spent more than this category can hold. Lower another category first to free up money."));
            return;
        }

        System.out.println();
        System.out.println(InputHelper.bold(Budget.CATEGORY_NAMES[pick]));
        System.out.printf("You can set it from %,.2f to %,.2f.%n", budget.spent[pick], maxAllowed);

        double amount = InputHelper.readNumber("New amount");

        // it cannot go above the limit or below what was already spent
        while (amount > maxAllowed || amount < budget.spent[pick]) {
            if (amount > maxAllowed) {
                System.out.println(InputHelper.red(String.format("  Too high. The most you can give is %,.2f.", maxAllowed)));
            } else {
                System.out.println(InputHelper.red(String.format("  Too low. You already spent %,.2f here.", budget.spent[pick])));
            }
            amount = InputHelper.readNumber("New amount");
        }

        budget.allotted[pick] = amount;
        System.out.println();
        System.out.println(InputHelper.bold("Category updated."));
    }
}
