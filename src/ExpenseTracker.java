public class ExpenseTracker {

    public static void recordExpense(Budget budget) {
        if (budget == null || budget.totalBudget == 0) {
            System.out.println(InputHelper.RED + "No budget found. Please set up a budget first." + InputHelper.RESET);
            return;
        }

        InputHelper.printTitle("Record an Expense");
        InputHelper.showCategoryList(budget);

        int choice = InputHelper.readChoice("Choose a category", 1, Budget.CATEGORY_NAMES.length);

        // the menu starts at 1 but arrays start at 0
        int index = choice - 1;

        double amount = InputHelper.readNumber("Expense amount");

        if (amount <= 0) {
            System.out.println(InputHelper.RED + "Expense amount must be greater than zero." + InputHelper.RESET);
            return;
        }

        // add to what was already spent in this category
        budget.spent[index] = InputHelper.roundMoney(budget.spent[index] + amount);
        double left = InputHelper.roundMoney(budget.allotted[index] - budget.spent[index]);

        System.out.println();
        System.out.printf(InputHelper.BOLD + "Recorded %,.2f under %s." + InputHelper.RESET + "%n", amount, Budget.CATEGORY_NAMES[index]);

        if (left < 0) {
            System.out.printf(InputHelper.RED + "Warning, %s is over budget by %,.2f." + InputHelper.RESET + "%n", Budget.CATEGORY_NAMES[index], -left);
        } else {
            System.out.printf("%s has " + InputHelper.BOLD + "%,.2f" + InputHelper.RESET + " left.%n", Budget.CATEGORY_NAMES[index], left);
        }
    }
}
