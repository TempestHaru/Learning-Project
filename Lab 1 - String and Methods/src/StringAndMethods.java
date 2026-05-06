public class StringAndMethods {
    public static void Plus (double a, double b) {
        double Sum = a + b;
        System.out.println("Sum of two floating numbers = " + Sum);
    }
    public static void Multiply (int x, int y ) {
        int Multi = x * y;
        System.out.println("Multiplication of two numbers = " + Multi);
    }
    public static void main(String[] args) {

        int a = 6;
        int b = 9;
        double x= 6.9;
        double y = 5.5;

        String First = "Khuong";
        char Middle = 'T';
        String Last = "Chau";
        String fullName = First + " " + Middle + " " + Last;
        System.out.println("My name is " + fullName);
        String Nationality = "Vietnam";
        System.out.println("Nationality: "+Nationality);

        Multiply(a,b);
        Plus(x,y);
    }

}
