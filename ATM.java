import java.util.HashMap;

import java.util.Scanner;

public class ATM {

private HashMap<String,

UserAccount> accounts = new HashMap<>();

private Scanner scanner = new Scanner(System.in);

public ATM() {

// Sample accounts

accounts.put("123456", new UserAccount("123456", 1234, 10000));

accounts.put("987654", new UserAccount("987654", 4321, 5000)); }

public void start() {

System.out.println("Welcome to the ATM");
System.out.print("Enter Card Number");

String cardNumber = scanner.nextLine();

UserAccount account = accounts.get(cardNumber); 

if (account == null) {

System.out.println("Card not recognized.");

return;

}

System.out.print("Enter PIN: ");

int pin = scanner.nextInt();


if (!account.authenticate (pin)) {

System.out.println("Invalid PIN.");

return;

}

System.out.println("Login successful!");

showMenu(account);

}

private void showMenu (UserAccount account) {

int choice;

do {

System.out.println("\nATM Menu:");

System.out.println("1.Balance Inquiry");

System.out.println("2.Withdraw");

System.out.println("3.Deposit");

System.out.println("4.Exit");

System.out.print("Selectoption: ");


System.out.print("Select option: ");

choice = scanner.nextInt();

switch (choice) {

case 1:

System.out.println("Your balance: ₹" + account.getBalance());

break;

case 2:

System.out.print("Enter amount to withdraw: ");

double withdrawAmount = scanner.nextDouble();

if

(account.withdraw(withdrawAmount))

System.out.println("Withdrawal successful.");

else

System.out.println("Insufficient balance.");

break;
case 3:

System.out.print("Enter amount to deposit: ");

double

depositAmount = scanner.nextDouble();

account.deposit (depositAmount);

System.out.println("Deposit successful.");

break;

case 4:

System.out.println("Thank you for using the ATM.");

break;

default:

System.out.println("Invalid choice.");

}

} while (choice != 4);

}

public static void main(String[] args) {

ATM atm = new ATM();

atm.start();

}

}
 class UserAccount {

private String cardNumber;

private int pin;

private double balance;

public UserAccount(String cardNumber, int pin, double balance) {

this.cardNumber = cardNumber;

this.pin = pin;

this.balance = balance;

}

public boolean authenticate(int enteredPin) {

return this.pin ==

enteredPin;

}

public double getBalance() {

return balance;

}

public void deposit (double amount) {

if (amount > 0)

balance += amount;

}

public boolean withdraw(double amount) {

if (amount > 0 && balance >=amount) {
balance -=amount;
return true;
}
return false;
}
}