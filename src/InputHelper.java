import java.util.Scanner;

public class InputHelper {
   public static final Scanner SCANNER = new Scanner (System.in);

   // set to false if the colors show up as strange symbols
   public static final boolean USE_COLOR = true;

   // wraps text in a color code, or returns it as is when colors are off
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

   // green when money is left, red when overspent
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
      printTitle("Student Budget Planner");
      System.out.println("  " + yellow("1") + "  Set up new budget");
      System.out.println("  " + yellow("2") + "  View my budget");
      System.out.println("  " + yellow("3") + "  Edit a category");
      System.out.println("  " + yellow("4") + "  Record an expense");
      System.out.println("  " + yellow("5") + "  Exit");
      line();
   }

   // keeps asking until the user types a valid number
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
               System.out.println(red("  Please type a number from 0 to 1,000,000,000."));
            }
         } else {
            System.out.println(red("  That is not a number. Please try again."));
         }

         SCANNER.nextLine();
      } while (valid==false);
      return number;
   }

   // keeps asking until the user types a whole number from min to max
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
               System.out.println(red("  Please type a number from " + min + " to " + max + "."));
            }
         } else {
            System.out.println(red("  That is not a whole number. Please try again."));
         }

         SCANNER.nextLine();
      } while (valid==false);
      return choice;
   }

   // short table used by the edit and record screens
   public static void showCategoryList(Budget budget) {
      System.out.println();
      System.out.println(bold(String.format("%-3s%-24s%12s%12s", "#", "Category", "Allotted", "Left")));
      for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
         double left = budget.allotted[i] - budget.spent[i];
         System.out.println(yellow(String.format("%-3d", i + 1))
            + String.format("%-24s%,12.2f", Budget.CATEGORY_NAMES[i], budget.allotted[i])
            + leftText(left));
      }
      System.out.println();
   }

   // full budget table with percent, spent, and totals
   public static void showSummary(Budget budget) {
      if (budget.totalBudget == 0) {
         System.out.println();
         System.out.println(yellow("No budget yet. Choose 1 in the menu to set one up."));
         return;
      }

      printTitle("My Budget");
      System.out.println("Total budget  " + bold(String.format("%,.2f", budget.totalBudget)));
      System.out.println();
      System.out.println(bold(String.format("%-3s%-24s%12s%8s%12s%12s", "#", "Category", "Allotted", "%", "Spent", "Left")));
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
            row += red("  Over");
         }
         System.out.println(row);
      }

      line();
      double totalLeft = budget.totalAllotted() - totalSpent;
      System.out.println(bold(String.format("%-27s%,12.2f%8s%,12.2f", "Total", budget.totalAllotted(), "", totalSpent))
         + leftText(totalLeft));
      System.out.println();
      System.out.println("Not yet allotted  " + yellow(String.format("%,.2f", budget.remainingToAllot())));
   }
}
