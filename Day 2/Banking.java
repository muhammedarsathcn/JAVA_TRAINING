import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * This is a program to implement Bank account processing and  consider it as a zero balance account
 *
 */
class BankAccount {


    public String name;
    private String accountNo;
    private String password;
    private double balance;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }


    BankAccount() {

    }

    BankAccount(String name, String accountNo, String password) {
        this.name = name;
        this.accountNo = accountNo;
        this.password = password;
    }


    /**
     * To withdraw the amount
     *
     * @param amount as int
     *
     */
    void withdraw(int amount) {
        if (amount <= 0) {
            System.out.println("Enter the valid Positive amount  and not zero");

        } else if (amount > this.balance) {
            System.out.println("Insufficient Fund");
        } else {
            System.out.println("Amount withdraw completed");
            balance -= amount;
        }
    }

    /**
     * To deposit the amount
     *
     * @param amount as int
     */
    void deposit(double amount) {
        if (amount <= 0) System.out.println("Amount should be positive");
        else this.balance += amount;
    }

    /**
     * Login func to authenticate the account holder
     *
     * @param accountNo    as String
     * @param userPassword as String
     * @return boolean
     */
    boolean login(String accountNo, String userPassword) {
        System.out.println("From login: " + accountNo);
        return this.accountNo.equals(accountNo) && this.password.equals(userPassword);
    }


    //getters and setters


    String getAccountNo() {
        return accountNo;
    }


    public String toString() {
        return "Name: " + name + "\nAccount No: " + accountNo + "\nBalance: " + balance;

    }

    /**
     * function to find the account from the bank accounts
     *
     * @param accounts  is the total accounts present in the list
     * @param accountNo is the account to find with this accountNo
     * @return BankAccount if it found or else null
     *
     */
    static BankAccount findAccount(List<BankAccount> accounts, String accountNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNo().equals(accountNo)) {
                return acc;


            }
        }
        return null;
    }

}

class Banking {

    public static void main(String[] args) {
        List<BankAccount> bankAccounts = new ArrayList<>();
        BankAccount account1 = new BankAccount("Holder1", "1234", "1234");


        BankAccount anonymousAccount = new BankAccount();
        System.out.println(anonymousAccount);


        bankAccounts.add(account1);


        Scanner scanner = new Scanner(System.in);
        while (true) {

            System.out.println("Enter 1 for deposit");
            System.out.println("Enter 2 for Withdraw");
            System.out.println("Enter 3 for Financial Statement");
            System.out.println("Enter 4 for Exit");

            int choice = scanner.nextInt();
            scanner.nextLine();


            System.out.println("Enter the Account No");
            String accountNo = scanner.next();


            BankAccount currentAccount = BankAccount.findAccount(bankAccounts, accountNo);


            if (currentAccount != null) {
                switch (choice) {
                    case 1:
                        amountDeposit(currentAccount, scanner);
                        break;
                    case 2:
                        System.out.println("Enter your password");
                        String password = scanner.next();
                        if (currentAccount.login(accountNo, password)) {
                            amountWithdrawal(currentAccount, scanner);
                        } else {
                            System.out.println("Invalid credentials");
                        }
                        break;
                    case 3:
                        System.out.println("Enter your password");
                        String passwordFinancialStatement = scanner.next();
                        if (currentAccount.login(accountNo, passwordFinancialStatement)) {
                            financialSummary(currentAccount);
                        } else {
                            System.out.println("Invalid credentials");
                        }
                        break;
                    case 4:
                        scanner.close();
                        System.exit(1);
                        break;
                    default:
                        System.out.println("Enter valid choice");
                        break;
                }
            } else {
                System.out.println("Account not founded");
            }

        }


    }


    /**
     * function to deposit the amount
     *
     * @param account is the account in which we need to deposit the amount
     * @param scanner to get the amount input from the user
     *
     */
    static void amountDeposit(BankAccount account, Scanner scanner) {
        System.out.println("Enter the Deposit Amount: ");
        int amount = scanner.nextInt();
        account.deposit(amount);

    }

    /**
     * function to withdraw the amount from the account
     *
     * @param account is the account from which need to withdraw
     * @param scanner to get the amount input from the user
     *
     */
    static void amountWithdrawal(BankAccount account, Scanner scanner) {
        System.out.println("Enter the withdrawal Amount: ");
        int amount = scanner.nextInt();
        account.withdraw(amount);
    }

    /**
     * function to show the financial summary of the account
     *
     * @param account is the account for which need to show financial summary
     *
     */
    static void financialSummary(BankAccount account) {
        System.out.println(account);
    }


}
