package JavaPackage;
import java.util.Scanner;

public class ATM 
{
public static void main(String[] args)
{
	int balance = 10000, withdraw, deposit;
	Scanner sc = new Scanner(System.in);
	
	while(true)
	{
		System.out.println("Welcom to ATM :");
		System.out.println("choose 1 for Withdraw");
		System.out.println("choose 2 for Deposit");
		System.out.println("choose 3 for Balance check");
		System.out.println("choose 4 for Exit");
		System.out.print("choose the operation to perform :");
		
		int choice = sc.nextInt();
		switch(choice)
		{
		case 1: System.out.println("Enter money to be withdraw: ");
		withdraw = sc.nextInt();
		if(balance >= withdraw)
		{
			balance = balance - withdraw;
			System.out.println("Please collect your Money");
		}
		else
		{
			System.out.println("Insufficient balance");
		}
		System.out.println(" ");
		break;
		
		case 2: System.out.println("Enter Money to deposited: ");
		deposit = sc.nextInt();
		balance = balance + deposit;
		System.out.println("Your Money sucessfully deposited");
		System.out.println(" ");
		break;
		
		case 3: System.out.println("balance : "+balance);
		System.out.println("");
        break;
        
		case 4: System.exit(0);
		}
	}
	
}
}
