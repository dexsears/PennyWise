public class Budget {

    public static final String[] CATEGORY_NAMES = {
        "Rent or boarding house",
        "Food",
        "Bills",
        "Transportation",
        "School needs",
        "Savings",
        "Emergency fund",
        "Personal and fun"
    };

    public double totalBudget = 0;

    // slot i of both arrays belongs to category i
    public double[] allotted = new double[CATEGORY_NAMES.length];
    public double[] spent = new double[CATEGORY_NAMES.length];

    public double totalAllotted() {
        double sum = 0;
        for (int i = 0; i < allotted.length; i++) {
            sum += allotted[i];
        }
        return sum;
    }

    // money not given to any category yet
    public double remainingToAllot() {
        return totalBudget - totalAllotted();
    }
}
