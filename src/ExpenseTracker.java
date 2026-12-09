public class ExpenseTracker {

    public static void recordExpense(Budget budget) {
        if (budget == null || budget.totalBudget == 0) {
            System.out.println(InputHelper.red("No budget found. Please set up a budget first."));
            return;
        }

        InputHelper.printTitle("Record an Expense");
        InputHelper.showCategoryList(budget);

        int choice = InputHelper.readChoice("Choose a category", 1, Budget.CATEGORY_NAMES.length);

        // the menu starts at 1 but arrays start at 0
        int index = choice - 1;

        double amount = InputHelper.readNumber("Expense amount");

        if (amount <= 0) {
            System.out.println(InputHelper.red("Expense amount must be greater than zero."));
            return;
        }

        // add to what was already spent in this category
        budget.spent[index] = Budget.round(budget.spent[index] + amount);
        double left = budget.left(index);

        System.out.println();
        System.out.println(InputHelper.green(String.format("Recorded %,.2f under %s.", amount, Budget.CATEGORY_NAMES[index])));

        if (left < 0) {
            System.out.println(InputHelper.red(String.format("Warning, %s is over budget by %,.2f.", Budget.CATEGORY_NAMES[index], -left)));
        } else {
            System.out.println(String.format("%s has ", Budget.CATEGORY_NAMES[index]) + InputHelper.green(String.format("%,.2f", left)) + " left.");
        }
    }
}
