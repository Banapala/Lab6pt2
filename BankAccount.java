
/**
 * This program simulates a bank account including balance, deposit quantities, and any other factors
 * affecting what happens to money once it enters a bank account
 * @author Felix Ponomarenko
 * @version v1.0
 * @since 10/26/2025
 */
public class BankAccount
{
    private double balance;
    private double deposit;
    private double withdraw;
    private double interest;
    private double monthlyIntRate;

    /**
     * Sets the monthlyIntRate
     */
    public BankAccount()
    {
       monthlyIntRate = 0.044/12;
    }

    /**
     * Sets the monthly interest rate 
     * @param inBalance starting balance
     * @param intRate annual interest rate
     */
    public BankAccount(int inBalance, double intRate) 
    {
        balance = inBalance;
        deposit = 0;
        withdraw = 0;
        interest = 0;
        monthlyIntRate = intRate/100/12;
    }
    /**
     * Sets the monthly interest rate
     * @param inBalance starting balance
     * @param intRate annual interest rate
     */
    public BankAccount(double inBalance, double intRate)
    {
        balance = inBalance;
        deposit = 0;
        withdraw = 0;
        interest = 0;
        monthlyIntRate = intRate/100/12;
    }
    /**
     * Makes a deposit
     */
    public void makeDeposit(double add)
    {
        deposit += add;
        balance += add;
    }
    /**
     * Changes deposits' value
     */
    public void makeDeposit(int add)
    {
        deposit += add;
        balance += add;
    }
    /**
     * Changes withdraws' value
     */
    public void makeWithdraw(double sub)
    {
        withdraw += sub;
        balance -= sub;
    }
    /**
     * Makes a withdrawal
     */
    public void makeWithdraw(int sub)
    {
        withdraw += sub;
        balance -= sub;
    }
    /**
     * Calculates the interest
     */
    public void calcInterest()
    {
        if (balance > 0)
        {
            double monthlyInterest = balance * monthlyIntRate;
            interest += monthlyInterest;
            balance += monthlyInterest;
        }
    }
    /**
     * Gets the current balance
     */
    public double getBalance() 
    {
        return balance;
    }
    /**
     * Gets the total amount deposited over time
     */
    public double getDeposit()
    {
        return deposit;
    }
    /**
     * Gets the total amount withdrawn  over time
     */
    public double getWithdraw()
    {
        return withdraw;
    }
    /**
     * Gets the total amount of interest accrued
     */
    public double getInterest()
    {
        return interest;
    }
}