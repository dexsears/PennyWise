public class ExpenseTracker {

    public static void recordExpense(Budget budget) {
        if (budget == null || budget.totalBudget == 0) {
            System.out.println(InputHelper.red("no budget found, set one up first."));
            return;
        }

        InputHelper.printTitle("record an expense");
        InputHelper.showCategoryList(budget);

        int choice = InputHelper.readChoice("pick a category", 1, Budget.CATEGORY_NAMES.length);
        int index = choice - 1;

        double amount = InputHelper.readNumber("expense amount");

        if (amount <= 0) {
            System.out.println(InputHelper.red("expense has to be more than zero"));
            return;
        }

        budget.spent[index] += amount;
        double left = budget.allotted[index] - budget.spent[index];

        System.out.println();
        System.out.println(InputHelper.green(String.format("recorded %,.2f under %s", amount, Budget.CATEGORY_NAMES[index])));

        if (left < 0) {
            System.out.println(InputHelper.red(String.format("careful, %s is over by %,.2f", Budget.CATEGORY_NAMES[index], -left)));
        } else {
            System.out.println(String.format("%s has ", Budget.CATEGORY_NAMES[index]) + InputHelper.green(String.format("%,.2f", left)) + " left.");
        }
    }
}
