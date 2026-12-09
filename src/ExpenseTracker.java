public class ExpenseTracker {

    public static void recordExpense(Budget budget) {
        if (budget == null || budget.totalBudget == 0) {
            System.out.println("no budget found, set one up first.");
            return;
        }

        InputHelper.printTitle("record an expense");
        InputHelper.showCategoryList(budget);

        int choice = InputHelper.readChoice("pick a category", 1, Budget.CATEGORY_NAMES.length);
        int index = choice - 1;

        double amount = InputHelper.readNumber("expense amount");

        if (amount <= 0) {
            System.out.println("expense has to be more than zero");
            return;
        }

        budget.spent[index] += amount;
        double left = budget.allotted[index] - budget.spent[index];

        System.out.println();
        System.out.printf("recorded %,.2f under %s%n", amount, Budget.CATEGORY_NAMES[index]);

        if (left < 0) {
            System.out.printf("careful, %s is over by %,.2f%n", Budget.CATEGORY_NAMES[index], -left);
        } else {
            System.out.printf("%s has %,.2f left.%n", Budget.CATEGORY_NAMES[index], left);
        }
    }
}
