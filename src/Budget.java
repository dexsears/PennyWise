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

    // allotted[i] and spent[i] belong to CATEGORY_NAMES[i]
    public double[] allotted = new double[CATEGORY_NAMES.length];
    public double[] spent = new double[CATEGORY_NAMES.length];

    // Adds up everything the student has put into categories so far
    public double totalAllotted() {
        double sum = 0;
        for (int i = 0; i < allotted.length; i++) {
            sum += allotted[i];
        }
        return sum;
    }

    // Money that is not given to any category yet
    public double remainingToAllot() {
        return totalBudget - totalAllotted();
    }
}
