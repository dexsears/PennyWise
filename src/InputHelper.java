import java.util.Scanner;

public class InputHelper {
   public static final Scanner SCANNER = new Scanner (System.in);

   public static void line() {
      for (int i = 0; i < 76; i++) {
         System.out.print("-");
      }
      System.out.println();
   }

   public static void printTitle(String title) {
      System.out.println();
      line();
      System.out.println(title);
      line();
   }

   public static void showMenu() {
      printTitle("student budget planner");
      System.out.println("  1  set up new budget");
      System.out.println("  2  view my budget");
      System.out.println("  3  edit a category");
      System.out.println("  4  record an expense");
      System.out.println("  5  exit");
      line();
   }

   public static double readNumber(String prompt) {
   double number=0;
   boolean valid=false;

      do {
         System.out.print(prompt + " > ");
         if (SCANNER.hasNextDouble()) {
            number=SCANNER.nextDouble();

            if (number >= 0 && number <= 1000000000) {
               valid=true;
            } else {
               System.out.println("  type a number from 0 to 1,000,000,000");
            }
         } else {
            System.out.println("  thats not a number, try again");
         }

         SCANNER.nextLine();
      } while (valid==false);
      return number;
   }

   public static int readChoice(String prompt, int min, int max) {
   int choice = 0;
   boolean valid = false;

      do {
         System.out.print(prompt + " > ");
         if (SCANNER.hasNextInt()) {
            choice=SCANNER.nextInt();

            if (choice >= min && choice <= max) {
               valid=true;
            } else {
               System.out.println("  pick a number from " + min + " to " + max + ".");
            }
         } else {
            System.out.println("  that's not a whole number, try again");
         }

         SCANNER.nextLine();
      } while (valid==false);
      return choice;
   }

   public static void showCategoryList(Budget budget) {
      System.out.println();
      System.out.printf("%-3s%-24s%12s%12s%n", "#", "category", "allotted", "left");
      for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
         double left = budget.allotted[i] - budget.spent[i];
         System.out.printf("%-3d%-24s%,12.2f%,12.2f%n", i + 1, Budget.CATEGORY_NAMES[i], budget.allotted[i], left);
      }
      System.out.println();
   }

   public static void showSummary(Budget budget) {
      if (budget.totalBudget == 0) {
         System.out.println();
         System.out.println("no budget yet, pick 1 in the menu to set one up");
         return;
      }

      printTitle("my budget");
      System.out.printf("total budget  %,.2f%n", budget.totalBudget);
      System.out.println();
      System.out.printf("%-3s%-24s%12s%8s%12s%12s%n", "#", "category", "allotted", "%", "spent", "left");
      line();

      double totalSpent = 0;
      for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
         double left = budget.allotted[i] - budget.spent[i];
         double percent = budget.allotted[i] / budget.totalBudget * 100;
         totalSpent += budget.spent[i];

         String note = "";
         if (left < 0) {
            note = "  over";
         }

         System.out.printf("%-3d%-24s%,12.2f%7.1f%%%,12.2f%,12.2f%s%n",
            i + 1, Budget.CATEGORY_NAMES[i], budget.allotted[i], percent, budget.spent[i], left, note);
      }

      line();
      System.out.printf("%-27s%,12.2f%8s%,12.2f%,12.2f%n",
         "total", budget.totalAllotted(), "", totalSpent, budget.totalAllotted() - totalSpent);
      System.out.println();
      System.out.printf("not yet allotted  %,.2f%n", budget.remainingToAllot());
   }
}
