/*
Name: Amarren Hopkins
Date: 4/2/26
Assignment SDC230 Performance Assesment - Account balance Calculations
Uh it's a bank account program very simple */
import java.util.Scanner;
import java.util.InputMismatchException;

//User exception
class NegativeBalanceException extends Exception {
    public NegativeBalanceException(String message){
        super(message);
    }
}
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Amarren Hopkins - Week 4 PA Account Balance Calculations");
        System.out.println();
        Scanner input = new Scanner (System.in);

        double bal = 0;

        //getting balancce
        System.out.println("Please enter your starting balance: ");
        try {
            bal = input.nextDouble();
        } catch (InputMismatchException e){
            System.out.println("Error: not a valid input for the balance try again");
            System.out.println(e);
            return;
        }

        double transaction = 1; //loop variable

        while (transaction != 0){
            try {
                System.out.println("Enter a credit or debit amount (0 to quit)");
                transaction = input.nextDouble();

                if(transaction == 0){
                    break;
                }
                //Checking for negative balance for debit
                if (bal + transaction < 0){
                    throw new NegativeBalanceException("Transaction failed: cannot have a negative balance.");
                }
                //if transaction is correct
                bal += transaction;
                System.out.println("Updated balance: "+ bal);
            }catch (NegativeBalanceException e){
                System.out.println("Exception occured:");
                System.out.println(e);

            }catch(InputMismatchException e){
                System.out.println("Exception occured");
                System.out.println(e);
                System.out.println("Error: You did not enter a valid number try again");

                input.next();
            }
        }
        //final output for the balance
        System.out.println("Your final balance is $"+ bal);
    }
}
