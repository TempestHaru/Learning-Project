public class Change {
    private final double QUARTERS = 0.25;
    private final double DIMES = 0.10;
    private final double NICKELS = 0.05;
    private final double PENNIES = 0.01;
    private double money;

    public Change(){
        money = 0.0;
    }

    public Change(double money){
        this.money = money;
    }

    public double getMoney() {return this.money;}
    public void setMoney(double money) {this.money = money;}

    public int quartersReturned(){return (int) (money/QUARTERS);}////Find the number quarters return

    public double moneyAfterQuarters(){return money%QUARTERS;}
    public int dimesReturned(){return (int) (moneyAfterQuarters()/DIMES);}

    public double moneyAfterDime(){return moneyAfterQuarters()%DIMES;}
    public int nickelsReturned(){return (int) (moneyAfterDime()/NICKELS);}

    public double moneyAfterNickel(){return moneyAfterDime() %NICKELS;}
    public int penniesReturned(){return  (int) (moneyAfterNickel()/PENNIES) + 1;}

    public String toString() {
        return "Correct change for " + this.money +
                        ": " + quartersReturned() + " quarters(s), " + dimesReturned() + " dime(s), " +
                        nickelsReturned() + " nickel(s), " + penniesReturned() + " pennies. \n";
    }
}
