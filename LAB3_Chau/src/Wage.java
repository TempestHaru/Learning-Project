public class Wage {
    private final double FED_INCOME_TAX = 0.1218;
    private final double MEDICARE = 0.0145;
    private final double SOCIALSEC = 0.042;
    private final double NYS_TAX = 0.0355;
    private final double NYC_TAX = 0.0228;
    private final double UNIONDUES = 10;
    private final double PAYRATE = 23.67;
    private double hour;
    private String name;

    public Wage() {
        this.hour = 0.00;
        this.name = " ";
    }

    public Wage(String name, double hour) {
        this.hour = hour;
        this.name = name;
    }
    public double getHour() {return this.hour;}
    public void setHour(double hour) {this.hour = hour;}
    public String getName() {return this.name;}
    public void setName(String name) {this.name = name;}
    public double grossPay(){
        return hour*PAYRATE;
    }

    public double FedIncomeTax(double grossPay) {
        return grossPay*FED_INCOME_TAX;
    }
    public double MedicareTax(double grossPay) {
        return grossPay*MEDICARE;
    }
    public double SocialSecTax(double grossPay){
        return grossPay*SOCIALSEC;
    }
    public double NYSTax(double grossPay){
        return grossPay* NYS_TAX;
    }
    public double NYCTax(double grossPay){
        return grossPay* NYC_TAX;
    }
    public double NetTakeHome(double grossPay, double FedIncomeTax, double MedicareTax, double SocialSecTax,double NYSTax, double NYCTax, double UNIONDUES){
        return grossPay - FedIncomeTax - MedicareTax - SocialSecTax - NYSTax - NYCTax - UNIONDUES;
    }


    public String toString() {
        String output = String.format("Number of hours worked in a week: %.1f%n",this.hour);
        output += String.format("Calculating gross pay and witholdings...%n");
        output += String.format("%n");
        output += String.format("Gross pay:       $   %.2f%n",grossPay());
        output += String.format("Fed income tax:  $   %.2f%n", FedIncomeTax(grossPay()));
        output += String.format("Medicare:        $   %.2f%n", MedicareTax(grossPay()));
        output += String.format("Social Security: $   %.2f%n", SocialSecTax(grossPay()));
        output += String.format("NYS income tax:  $   %.2f%n", NYSTax(grossPay()));
        output += String.format("NYS income tax:  $   %.2f%n", NYCTax(grossPay()));
        output += String.format("Union due:       $   %.2f%n", UNIONDUES);
        output += String.format("                 -----------%n");
        output += String.format("Net-take hom pay:$   %.2f%n", NetTakeHome(grossPay(),FedIncomeTax(grossPay()),MedicareTax(grossPay()),SocialSecTax(grossPay()),NYSTax(grossPay()),NYCTax(grossPay()),UNIONDUES));
        return  output;
    }
}


