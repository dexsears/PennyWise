import java.util.Scanner;

public class InputHelper {
   public static final Scanner SCANNER = new Scanner (System.in);
   public static final boolean USE_COLOR = true;

   public static String paint(String code, String text) {
      if (USE_COLOR) {
         return code + text + "\u001B[0m";
      }
      return text;
   }

   public static String red(String text) {
      return paint("\u001B[31m", text);
   }

   public static String green(String text) {
      return paint("\u001B[32m", text);
   }

   public static String yellow(String text) {
      return paint("\u001B[33m", text);
   }

   public static String cyan(String text) {
      return paint("\u001B[1;36m", text);
   }

   public static String gray(String text) {
      return paint("\u001B[90m", text);
   }

   public static String bold(String text) {
      return paint("\u001B[1m", text);
   }

   public static String leftText(double left) {
      String text = String.format("%,12.2f", left);
      if (left < 0) {
         return red(text);
      }
      return green(text);
   }

   public static void line() {
      String dashes = "";
      for (int i = 0; i < 76; i++) {
         dashes += "-";
      }
      System.out.println(gray(dashes));
   }

   public static void printTitle(String title) {
      System.out.println();
      line();
      System.out.println(cyan(title));
      line();
   }

   public static void showMenu() {
      printTitle("student budget planner");
      System.out.println("  " + yellow("1") + "  set up new budget");
      System.out.println("  " + yellow("2") + "  view my budget");
      System.out.println("  " + yellow("3") + "  edit a category");
      System.out.println("  " + yellow("4") + "  record an expense");
      System.out.println("  " + yellow("5") + "  exit");
      line();
   }

   public static double readNumber(String prompt) {
   double number=0;
   boolean valid=false;

      do {
         System.out.print(bold(prompt) + yellow(" > "));
         if (SCANNER.hasNextDouble()) {
            number=SCANNER.nextDouble();

            if (number >= 0 && number <= 1000000000) {
               valid=true;
            } else {
               System.out.println(red("  type a number from 0 to 1,000,000,000"));
            }
         } else {
            System.out.println(red("  thats not a number, try again"));
         }

         SCANNER.nextLine();
      } while (valid==false);
      return number;
   }

   public static int readChoice(String prompt, int min, int max) {
   int choice = 0;
   boolean valid = false;

      do {
         System.out.print(bold(prompt) + yellow(" > "));
         if (SCANNER.hasNextInt()) {
            choice=SCANNER.nextInt();

            if (choice >= min && choice <= max) {
               valid=true;
            } else {
               System.out.println(red("  pick a number from " + min + " to " + max + "."));
            }
         } else {
            System.out.println(red("  that's not a whole number, try again"));
         }

         SCANNER.nextLine();
      } while (valid==false);
      return choice;
   }

   public static void showCategoryList(Budget budget) {
      System.out.println();
      System.out.println(bold(String.format("%-3s%-24s%12s%12s", "#", "category", "allotted", "left")));
      for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
         double left = budget.allotted[i] - budget.spent[i];
         System.out.println(yellow(String.format("%-3d", i + 1))
            + String.format("%-24s%,12.2f", Budget.CATEGORY_NAMES[i], budget.allotted[i])
            + leftText(left));
      }
      System.out.println();
   }

   public static void showSummary(Budget budget) {
      if (budget.totalBudget == 0) {
         System.out.println();
         System.out.println(yellow("no budget yet, pick 1 in the menu to set one up"));
         return;
      }

      printTitle("my budget");
      System.out.println("total budget  " + bold(String.format("%,.2f", budget.totalBudget)));
      System.out.println();
      System.out.println(bold(String.format("%-3s%-24s%12s%8s%12s%12s", "#", "category", "allotted", "%", "spent", "left")));
      line();

      double totalSpent = 0;
      for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
         double left = budget.allotted[i] - budget.spent[i];
         double percent = budget.allotted[i] / budget.totalBudget * 100;
         totalSpent += budget.spent[i];

         String row = yellow(String.format("%-3d", i + 1))
            + String.format("%-24s%,12.2f%7.1f%%%,12.2f", Budget.CATEGORY_NAMES[i], budget.allotted[i], percent, budget.spent[i])
            + leftText(left);
         if (left < 0) {
            row += red("  over");
         }
         System.out.println(row);
      }

      line();
      double totalLeft = budget.totalAllotted() - totalSpent;
      System.out.println(bold(String.format("%-27s%,12.2f%8s%,12.2f", "total", budget.totalAllotted(), "", totalSpent))
         + leftText(totalLeft));
      System.out.println();
      System.out.println("not yet allotted  " + yellow(String.format("%,.2f", budget.remainingToAllot())));
   }
}
