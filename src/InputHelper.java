import java.util.Scanner;

public class InputHelper {
   public static final Scanner SCANNER = new Scanner (System.in);
   
   public static void showMenu() {
      System.out.print("");
      System.out.println("===== STUDENT BUDGET PLANNER =====");
      System.out.println("1 - Set up new budget");
      System.out.println("2 - View my budget");
      System.out.println("3 - Edit a category");
      System.out.println("4 - Record an expense");
      System.out.println("5 - Exit");
   }
   
   public static double readNumber(String prompt) {
   double number=0;
   boolean valid=false;
   
      System.out.println(prompt);
      do {
         if (SCANNER.hasNextDouble()) {
            number=SCANNER.nextDouble();
         
            if (number >= 0 && number <= 1000000000) {
               System.out.println("You typed: " + number);
               valid=true;
            } else {
               System.out.print("Please type a number from 0 to 1000000000.");
            }
         } else {
            System.out.print("That is not a number. Please try again.");
         }
         
         SCANNER.nextLine();
      } while (valid==false);
      return number;
   }
         
   public static int readChoice(String prompt, int min, int max) {   
   int choice = 0;
   boolean valid = false;
   
      System.out.println(prompt);
      do {
         if (SCANNER.hasNextInt()) {
            choice=SCANNER.nextInt();
         
            if (choice >= min && choice <= max) {
               System.out.println("You chose: " + choice);
               valid=true;
            } else {
               System.out.print("Please type a number from 1 to 5.");
            }
         } else {
            System.out.print("That is not a whole number. Please try again.");
         }
         
         SCANNER.nextLine();
      } while (valid==false);
      return choice;
   }
   
   public static void showSummary(Budget budget) {
      System.out.println();
      System.out.println("===== MY BUDGET =====");
      System.out.printf("Total budget: %.2f%n", budget.totalBudget);
      System.out.println();

      for (int i = 0; i < Budget.CATEGORY_NAMES.length; i++) {
         double left = budget.allotted[i] - budget.spent[i];
   
         double percent = 0;
         if (budget.totalBudget > 0) {
            percent = budget.allotted[i]/budget.totalBudget * 100;
         }
   
         System.out.println((i + 1) + ". " + Budget.CATEGORY_NAMES[i]);
         System.out.printf("   Allotted: %.2f (%.1f%%) | Spent: %.2f | Left: %.2f%n",budget.allotted[i],percent,budget.spent[i], left);
      }
         System.out.println();
         System.out.printf("Not yet allotted: %.2f%n", budget.remainingToAllot());
   }
}
