package com.atm;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		double balance=1000;
		int choice;
		double amount;
		while(true) {
			System.out.println("\n ATM MENU ");
			System.out.println("1. Check Balance ");
			System.out.println("2. Deposit Money ");
			System.out.println("3. Withdraw Money ");
			System.out.println("4. Exit ");
			System.out.print(" Choose an option ");
			choice=sc.nextInt();
		
		switch(choice) {
		  case 1:
			System.out.println(" Current Balance: " + balance);
			break;
		  case 2:
			  System.out.println(" Enter amount to deposit: " );
			  amount = sc.nextDouble();
			  if(amount>0) {
				  balance=balance+amount;
              System.out.println(+amount +"Deposit Successful!");
			  System.out.println("Current Balance: " + balance);
			  }else {
				  System.out.println("Invalid Amount");
			  }
			  break;
		  case 3:
			  System.out.println("Enter amount to withdraw: ");
			  amount=sc.nextDouble();
			  if(amount<=0) {
				  System.out.println("Invalid Amount!");
			  }else if(amount <= balance) {
				  balance=balance-amount;
				  System.out.println("Withdrawal Successful");
				  System.out.println("Current Balance: " + balance);
			  }else {
				  System.out.println("Insufficient Balance!");
			  }
			  break;
		  case 4:
			  System.out.println("Thank you for using our ATM.");
			  sc.close();
			  return;
			  default:
				  System.out.println("Invalid Choice!");
		}

	}
	}
}
