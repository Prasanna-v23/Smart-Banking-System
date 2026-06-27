import java.util.Scanner;

class Customer
{
    private String name;
    private String username;
    private String password;
    private double balance;

    Customer(String name, String username, String password)
    {
        this.name = name;
        this.username = username;
        this.password = password;
        balance = 0;
    }

    public String getUsername()
    {
        return username;
    }

    public String getPassword()
    {
        return password;
    }

    public void deposit(double amount)
    {
        balance = balance + amount;
        System.out.println("Amount Deposited Successfully.");
    }

    public void withdraw(double amount)
    {
        if(amount <= balance)
        {
            balance = balance - amount;
            System.out.println("Amount Withdrawn Successfully.");
        }
        else
        {
            System.out.println("Insufficient Balance.");
        }
    }

    public void checkBalance()
    {
        System.out.println("Current Balance : " + balance);
    }
}

public class SmartBankingSystem
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Customer customers[] = new Customer[10];
        int count = 0;

        int choice;

        do
        {
            System.out.println("\n====== SMART BANKING SYSTEM ======");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice : ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1:

                    if(count == 10)
                    {
                        System.out.println("Customer Limit Reached.");
                        break;
                    }

                    System.out.print("Enter Name : ");
                    String name = sc.next();

                    System.out.print("Enter Username : ");
                    String username = sc.next();

                    System.out.print("Enter Password : ");
                    String password = sc.next();

                    customers[count] = new Customer(name, username, password);
                    count++;

                    System.out.println("Registration Successful.");
                    break;

                case 2:

                    System.out.print("Enter Username : ");
                    String user = sc.next();

                    System.out.print("Enter Password : ");
                    String pass = sc.next();

                    Customer currentCustomer = null;

                    for(int i = 0; i < count; i++)
                    {
                        if(customers[i].getUsername().equals(user) &&
                           customers[i].getPassword().equals(pass))
                        {
                            currentCustomer = customers[i];
                            break;
                        }
                    }

                    if(currentCustomer == null)
                    {
                        System.out.println("Invalid Username or Password.");
                    }
                    else
                    {
                        System.out.println("Login Successful.");

                        int customerChoice;

                        do
                        {
                            System.out.println("\n----- CUSTOMER MENU -----");
                            System.out.println("1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Check Balance");
                            System.out.println("4. Logout");
                            System.out.print("Enter your choice : ");

                            customerChoice = sc.nextInt();

                            switch(customerChoice)
                            {
                                case 1:

                                    System.out.print("Enter Deposit Amount : ");
                                    double deposit = sc.nextDouble();
                                    currentCustomer.deposit(deposit);
                                    break;

                                case 2:

                                    System.out.print("Enter Withdraw Amount : ");
                                    double withdraw = sc.nextDouble();
                                    currentCustomer.withdraw(withdraw);
                                    break;

                                case 3:

                                    currentCustomer.checkBalance();
                                    break;

                                case 4:

                                    System.out.println("Logged Out Successfully.");
                                    break;

                                default:

                                    System.out.println("Invalid Choice.");
                            }

                        }while(customerChoice != 4);
                    }

                    break;

                case 3:

                    System.out.println("Thank You for Using Smart Banking System.");
                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        }while(choice != 3);

        sc.close();
    }
}