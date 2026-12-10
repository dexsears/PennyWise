import java.util.Scanner;

public class InputHelper {
   public static final Scanner SCANNER = new Scanner (System.in);

   // console colors, set all of these to empty quotes if the colors look broken
   public static final String RESET = "\u001B[0m";
   public static final String RED = "\u001B[31m";
   public static final String YELLOW = "\u001B[33m";
   public static final String GRAY = "\u001B[90m";
   public static final String BOLD = "\u001B[1m";
   public static final String BOLD_RED = "\u001B[1;31m";
   public static final String BLUE = "\u001B[1;94m";

   public static final String LINE = "----------------------------------------------------------------------------";

   // rounds money to 2 decimals so tiny math errors do not show up
   public static double roundMoney(double amount) {
      return Math.round(amount * 100) / 100.0;
   }

   public static void printTitle(String title) {
      System.out.println();
      System.out.println(RED + LINE + RESET);
      System.out.println(BOLD + title + RESET);
      System.out.println(RED + LINE + RESET);
   }

   public static void showMenu() {
      System.out.println();
      System.out.println(RED + LINE + RESET);
      System.out.println(BOLD_RED + "Penny" + BLUE + "wise" + RESET + GRAY + "  Student budget planner" + RESET);
      System.out.println(RED + LINE + RESET);
      System.out.println("  " + YELLOW + "1" + RESET + "  Set up new budget");
      System.out.println("  " + YELLOW + "2" + RESET + "  View my budget");
      System.out.println("  " + YELLOW + "3" + RESET + "  Edit a category");
      System.out.println("  " + YELLOW + "4" + RESET + "  Record an expense");
      System.out.println("  " + YELLOW + "5" + RESET + "  Exit");
      System.out.println(RED + LINE + RESET);
   }

   // keeps asking until the user types a valid number
   public static double readNumber(String prompt) {
   double number=0;
   boolean valid=false;

      do {
         System.out.print(BOLD + prompt + RESET + YELLOW + " > " + RESET);
         String text = SCANNER.nextLine();
         text = text.trim();

         // commas only count as thousands separators, like 1,500
         if (text.matches("\\d{1,3}(,\\d{3})+(\\.\\d+)?")) {
            text = text.replace(",", "");
         }

         try {
            number = Double.parseDouble(text);

            if (number >= 0 && number <= 1000000000) {
               valid=true;
            } else {
               System.out.println(RED + "  Please type a number from 0 to 1,000,000,000." + RESET);
            }
         } catch (NumberFormatException e) {
            System.out.println(RED + "  That is not a number. Please try again." + RESET);
         }
      } while (valid==false);
      return roundMoney(number);
   }

   // keeps asking until the user types a whole number from min to max
   public static int readChoice(String prompt, int min, int max) {
   int choice = 0;
   boolean valid = false;

      do {
         System.out.print(BOLD + prompt + RESET + YELLOW + " > " + RESET);
         String text = SCANNER.nextLine();
         text = text.trim();

         try {
            choice = Integer.parseInt(text);

            if (choice >= min && choice <= max) {
               valid=true;
            } else {
               System.out.println(RED + "  Please type a number from " + min + " to " + max + "." + RESET);
            }
         } catch (NumberFormatException e) {
            System.out.println(RED + "  That is not a whole number. Please try again." + RESET);
         }
      } while (valid==false);
      return choice;
   }

   // short table used by the edit and record screens
   public static void showCategoryList(Budget budget) {
      System.out.println();
      System.out.printf(BOLD + "%-3s%-24s%12s%12s" + RESET + "%n", "#", "Category", "Allotted", "Left");

      for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
         double left = roundMoney(budget.allotted[i] - budget.spent[i]);

         System.out.printf(YELLOW + "%-3d" + RESET + "%-24s%,12.2f", i + 1, Budget.CATEGORY_NAMES[i], budget.allotted[i]);
         if (left < 0) {
            System.out.printf(RED + "%,12.2f" + RESET + "%n", left);
         } else {
            System.out.printf(BOLD + "%,12.2f" + RESET + "%n", left);
         }
      }
      System.out.println();
   }

   // full budget table with percent, spent, and totals
   public static void showSummary(Budget budget) {
      if (budget.totalBudget == 0) {
         System.out.println();
         System.out.println(YELLOW + "No budget yet. Choose 1 in the menu to set one up." + RESET);
         return;
      }

      printTitle("My Budget");
      System.out.printf("Total budget  " + BOLD + "%,.2f" + RESET + "%n", budget.totalBudget);
      System.out.println();
      System.out.printf(BOLD + "%-3s%-24s%12s%8s%12s%12s" + RESET + "%n", "#", "Category", "Allotted", "%", "Spent", "Left");
      System.out.println(RED + LINE + RESET);

      double totalSpent = 0;
      for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
         double left = roundMoney(budget.allotted[i] - budget.spent[i]);
         double percent = budget.allotted[i] / budget.totalBudget * 100;
         totalSpent = totalSpent + budget.spent[i];

         System.out.printf(YELLOW + "%-3d" + RESET + "%-24s%,12.2f%7.1f%%%,12.2f", i + 1, Budget.CATEGORY_NAMES[i], budget.allotted[i], percent, budget.spent[i]);
         if (left < 0) {
            System.out.printf(RED + "%,12.2f  Over" + RESET + "%n", left);
         } else {
            System.out.printf(BOLD + "%,12.2f" + RESET + "%n", left);
         }
      }

      totalSpent = roundMoney(totalSpent);
      double totalAllotted = roundMoney(budget.totalAllotted());
      double totalLeft = roundMoney(totalAllotted - totalSpent);

      System.out.println(RED + LINE + RESET);
      System.out.printf(BOLD + "%-27s%,12.2f%8s%,12.2f" + RESET, "Total", totalAllotted, "", totalSpent);
      if (totalLeft < 0) {
         System.out.printf(RED + "%,12.2f" + RESET + "%n", totalLeft);
      } else {
         System.out.printf(BOLD + "%,12.2f" + RESET + "%n", totalLeft);
      }

      System.out.println();
      System.out.printf("Not yet allotted  " + YELLOW + "%,.2f" + RESET + "%n", roundMoney(budget.remainingToAllot()));
   }
}
