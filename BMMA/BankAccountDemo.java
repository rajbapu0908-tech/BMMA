import java.util.Scanner;

class BankAccount {
    String accountId;
    String accountHolderName;
    double balance;

    void assignValues(String id, String name, double bal) {
        accountId = id;
        accountHolderName = name;
        balance = bal;
    }

    void displayValues() {
        System.out.println("Account ID: " + accountId);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println("---------------------------");
    }
}

public class BankAccountDemo {
    public static void searchAccount(BankAccount[] accounts, String searchId) {
        boolean found = false;

        for (BankAccount acc : accounts) {
            if (acc.accountId.equals(searchId)) {
                System.out.println("Account Found:");
                acc.displayValues();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Account with ID " + searchId + " not found.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount[] accounts = new BankAccount[5];
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = new BankAccount();
            System.out.println("Enter details for Account " + (i + 1));
            System.out.print("Account ID: ");
            String id = sc.nextLine();
            System.out.print("Account Holder Name: ");
            String name = sc.nextLine();
            System.out.print("Balance: ");
            double bal = sc.nextDouble();
            sc.nextLine(); // clear buffer
            accounts[i].assignValues(id, name, bal);
        }
        System.out.println("\nAll Bank Accounts:");
        for (BankAccount acc : accounts) {
            acc.displayValues();
        }
        System.out.print("Enter Account ID to search: ");
        String searchId = sc.nextLine();
        searchAccount(accounts, searchId);
        sc.close();
    }
}
