public class ExpenseTracker {

    public static void recordExpense(Budget budget) {
        if (budget == null) {
            System.out.println("No budget found. Please set up a budget first.");
            return;
        }

        System.out.println("\n--- Record an Expense ---");

        for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
            System.out.println((i + 1) + ". " + Budget.CATEGORY_NAMES[i]);
        }

        int choice = InputHelper.readChoice(
            "Choose a category: ",
            1,
            Budget.CATEGORY_NAMES.length
        );
        int index = choice - 1;

        double amount = InputHelper.readNumber("Enter expense amount: ");

        if (amount <= 0) {
            System.out.println("Expense amount must be greater than zero.");
            return;
        }

        budget.spent[index] += amount;
        double left = budget.allotted[index] - budget.spent[index];

        System.out.println("Recorded " + amount + " under " + Budget.CATEGORY_NAMES[index] + ".");

        if (left < 0) {
            System.out.println("Warning: " + Budget.CATEGORY_NAMES[index] + " is below zero! Left: " + left);
        } else {
            System.out.println("Left in " + Budget.CATEGORY_NAMES[index] + ": " + left);
        }
    }
}
