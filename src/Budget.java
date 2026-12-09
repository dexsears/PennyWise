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

    // rounds money to 2 decimals so tiny math errors never show up
    public static double round(double value) {
        return Math.round(value * 100) / 100.0;
    }

    public double totalAllotted() {
        double sum = 0;
        for (int i = 0; i < allotted.length; i++) {
            sum += allotted[i];
        }
        return round(sum);
    }

    public double totalSpent() {
        double sum = 0;
        for (int i = 0; i < spent.length; i++) {
            sum += spent[i];
        }
        return round(sum);
    }

    // money left in category i
    public double left(int i) {
        return round(allotted[i] - spent[i]);
    }

    // money not given to any category yet
    public double remainingToAllot() {
        return round(totalBudget - totalAllotted());
    }
}
