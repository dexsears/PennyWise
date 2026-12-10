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
        System.out.println(InputHelper.BOLD + "Your data is saved. Thanks for using " + InputHelper.BOLD_RED + "Penny" + InputHelper.BLUE + "wise" + InputHelper.BOLD + "!" + InputHelper.RESET);
    }

    // asks for the total, then how much goes to each category
    static void setupBudget(Budget budget) {
        InputHelper.printTitle("Set Up New Budget");
        budget.totalBudget = InputHelper.readNumber("Total budget");
        while (budget.totalBudget == 0) {
            System.out.println(InputHelper.RED + "  Total budget must be greater than zero." + InputHelper.RESET);
            budget.totalBudget = InputHelper.readNumber("Total budget");
        }

        // money not given to a category yet
        double remaining = budget.totalBudget;

        for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
            System.out.println();
            System.out.println(InputHelper.YELLOW + "[" + (i + 1) + "/" + Budget.CATEGORY_NAMES.length + "]" + InputHelper.RESET + " " + InputHelper.BOLD + Budget.CATEGORY_NAMES[i] + InputHelper.RESET);
            System.out.printf("Money left to give out  " + InputHelper.YELLOW + "%,.2f" + InputHelper.RESET + "%n", remaining);
            double amount = InputHelper.readNumber("Amount");

            while (amount > remaining) {
                System.out.println(InputHelper.RED + "  That is more than what is left. Try again." + InputHelper.RESET);
                amount = InputHelper.readNumber("Amount");
            }

            budget.allotted[i] = amount;
            budget.spent[i] = 0;
            remaining = InputHelper.roundMoney(remaining - amount);
        }

        System.out.println();
        System.out.println(InputHelper.BOLD + "Budget set up." + InputHelper.RESET);
        InputHelper.showSummary(budget);
    }

    // changes the amount for one category
    static void editCategory(Budget budget) {
        if (budget.totalBudget == 0) {
            System.out.println(InputHelper.RED + "Set up a budget first." + InputHelper.RESET);
            return;
        }

        InputHelper.printTitle("Edit a Category");
        InputHelper.showCategoryList(budget);

        int pick = InputHelper.readChoice("Which category", 1, Budget.CATEGORY_NAMES.length) - 1;

        // a category can grow by the money not given out yet
        double maxAllowed = InputHelper.roundMoney(budget.allotted[pick] + budget.remainingToAllot());

        // no valid amount exists here, so stop instead of looping forever
        if (maxAllowed < budget.spent[pick]) {
            System.out.println();
            System.out.println(InputHelper.RED + "You have already spent more than this category can hold. Lower another category first to free up money." + InputHelper.RESET);
            return;
        }

        System.out.println();
        System.out.println(InputHelper.BOLD + Budget.CATEGORY_NAMES[pick] + InputHelper.RESET);
        System.out.printf("You can set it from %,.2f to %,.2f.%n", budget.spent[pick], maxAllowed);

        double amount = InputHelper.readNumber("New amount");

        // it cannot go above the limit or below what was already spent
        while (amount > maxAllowed || amount < budget.spent[pick]) {
            if (amount > maxAllowed) {
                System.out.printf(InputHelper.RED + "  Too high. The most you can give is %,.2f." + InputHelper.RESET + "%n", maxAllowed);
            } else {
                System.out.printf(InputHelper.RED + "  Too low. You already spent %,.2f here." + InputHelper.RESET + "%n", budget.spent[pick]);
            }
            amount = InputHelper.readNumber("New amount");
        }

        budget.allotted[pick] = amount;
        System.out.println();
        System.out.println(InputHelper.BOLD + "Category updated." + InputHelper.RESET);
    }
}
