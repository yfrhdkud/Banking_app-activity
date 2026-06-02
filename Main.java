import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        boolean infiniteLoop = true;
        double[] accountBalance = new double[1000];

        String[] accountName = new String[1000];

        int option, size = 100;

        while (infiniteLoop){
            System.out.println("Welcome to Codingal backing services");
            System.out.println("Banking menu: ");
            System.out.println("Select any one option from below");
            System.out.println("1. Add customer");
            System.out.println("2. Change customer name");
            System.out.println("3. Check account balance");
            System.out.println("4. Update account balance");
            System.out.println("5. Summary of all accounts");
            System.out.println("6. quit");

            Scanner scan = new Scanner(System.in);
            option = scan.nextInt();

            if(option == 1){
                System.out.println("\nAdd customer name:");
                scan.nextLine();
                
                System.out.println("\nEnter Customer name");
                String name = scan.nextLine();
                accountName[size] = name;
                System.out.println("Enter opening balance: ");
                double amt = scan.nextDouble();
                accountBalance[size] = amt;

                System.out.println("Account created successfuly. \n");
                System.out.println("Account Details: \n");
                System.out.println("Account number: " + (size));
                System.out.println("Account name: " + accountName[size]);
                System.out.println("Account balance: " + accountBalance[size] + " Rs");

                System.out.println("===================================");
                size += 1;
            } else if(option == 2){
                System.out.println("\nChange Customer Name Menu");
                System.out.println("\nEnter your Account name: ");
                int accountIndex;
                String temp;

                accountIndex = scan.nextInt();
                scan.nextLine();
                if(accountIndex > size){
                    System.out.println("Account does not exist");
                    System.out.println("Terminating......");
                } else{
                    temp= accountName[accountIndex];
                    System.out.print("Enter your new name: ");
                    String name = scan.nextLine();
                    accountName[accountIndex] = name;
                    System.out.println("Name is successfully updated from " + temp + " to " + name + "\n");
                    System.out.println("===================================");
                }
            } else if(option == 3){
                System.out.println("\nCheck account balance menu");
                System.out.print("\nEnter your account number");

                int accountIndex;
                accountIndex = scan.nextInt();

                if(accountIndex > size){
                    System.out.println("Account does not exist");
                    System.out.println("Terminating...");
                } else{
                    System.out.println(accountName[accountIndex] + " Your balance is " + accountBalance[accountIndex] + "Rs.");
                    System.out.println("===================================");

                }
            } else if(option == 4){
                System.out.println("\nUpdate Account balance menu");
                System.out.print("\nEnter your account number");

                 int accountIndex;
                accountIndex = scan.nextInt();

                if(accountIndex > size){
                    System.out.println("Account does not exist");
                    System.out.println("Terminating...");
                } else{
                    System.out.println("Enter the amount to be deposited");
                    double amt =scan.nextDouble();

                    accountBalance[accountIndex] += amt;
                    System.out.println(accountName[accountIndex] + " Your balance is " + accountBalance[accountIndex] + "Rs.");
                    System.out.println("===================================");

                }

            } else if(option == 5){
                System.out.println("Account registrated");
                 
                for(int i = 100; i< size; i++){
                    System.out.println("Account number: " + i + ", Name: " + accountName[i]+ " , Balance: " + accountBalance[i]+ "Rs.\n");
                }
            } else if(option==6){
                System.out.println("Terminating...");
            } else{
                System.out.println("Invalid input");
                System.out.println("Terminating...");
            }
        }
    }
}