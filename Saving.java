public class Saving extends Account
{   
    private double interestRate;
    
    public Saving(int theAccountNumber, int thePIN,double theAvailableBalance, double theTotalBalance)
    {
        super(theAccountNumber,thePIN,theAvailableBalance, theTotalBalance);
        interestRate = 0.005;
    }

    public double getInterestRate()
    {
        return interestRate;
    }
    
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }
    
}
