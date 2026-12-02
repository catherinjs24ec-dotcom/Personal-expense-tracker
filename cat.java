import java.util.Scanner;
public class ProjectName {

    

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double income = 0;
        double totalExpense = 0;

        while (true) {

            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. View Summary");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter income: ");
                    income += sc.nextDouble();
                    System.out.println("Income added successfully!");
                    break;

                case 2:
                    System.out.print("Enter expense category: ");
                    String category = sc.next();

                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();

                    if (amount > 0 && amount <= income - totalExpense) {
                        totalExpense += amount;
                        System.out.println(category + " expense added!");
                    } else {
                        System.out.println("Invalid amount or insufficient balance!");
                    }
                    break;

                case 3:
                    System.out.println("\n----- SUMMARY -----");
                    System.out.println("Total Income: Rs." + income);
                    System.out.println("Total Expenses: Rs." + totalExpense);
                    System.out.println("Remaining Balance: Rs."
                            + (income - totalExpense));
                    break;

                case 4:
                    System.out.println("Thank you for using Expense Tracker!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}



