public class Cheque extends Account
{
    private int limit = 10000;
    
    public Cheque(int theAccountNumber, int thePIN, double theAvailableBalance, double theTotalBalance)
    {
        super(theAccountNumber, thePIN, theAvailableBalance, theTotalBalance);
        
    }

    public int getlimit()
    {
        return limit;
    }
    
    public void setlimit(int limit) {
        this.limit = limit;
    }
}
