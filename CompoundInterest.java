import java.util.*;

public class CompoundInterest {
    public static void main(String[] args) {

        //Create input scanner for taking input from user
        Scanner input = new Scanner(System.in);

        //Welcoming the user for vising our Compound Interest calculator
        System.out.println("\n-- Welcome to the program of Compound Interest --");

        //Takes Pricinple Amount from the user
        System.out.print("\nPlease enter the Principle Amount: ");
        double principleAmount = input.nextDouble();

        //Takes Annual Interest Rate from user
        System.out.print("Please enter the Annual nominal Interest Rate in Percente: ");
        double annualInterestRate = input.nextDouble();

        //Takes Compound Year of Interest from user1
        System.out.print("Please enter the number of times the Interest is compounded per year: ");
        int interestCompoundedPerYear = input.nextInt();

        //Takes number of years from the user
        System.out.print("Please enter the number of years: ");
        int numberOfYears = input.nextInt();

        //Applying the formula of Compound Interest for calculating Copound Interest
        double amount = principleAmount * Math.pow((1 + annualInterestRate/interestCompoundedPerYear),numberOfYears);

        //Printing the Compound Interest That user want
        System.out.println("\nThe Compound Interest is: " + amount);

    }
}
