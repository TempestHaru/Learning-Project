public class Test {
    public static void main(String[] args) {
        int[] a = new int[10];
        a = new int[]{3, 8, 1, 6, 9, 8, 2, 4};
        for (int i = 0; i < a.length; i += 2){
            if ( a[i] % 2 == 0) {
                System.out.print(a[i] + " \t ");
            }
        }
        System.out.println();

        System.out.println(sign(1));


        int sum = 0;
        int i = 0;
        while (i < 5){
            sum = sum + i;
            i++;
        }

        System.out.print(i);
        System.out.print(" ");
        System.out.print(sum);
        System.out.println();
        Time myTime = new Time();
        Time yourTime = new Time(6,70);

        System.out.println("myTime = " + myTime.toString()); // myTime = 1:00
        System.out.println("yourTime = " + yourTime.toString()); // myTime = 6:70

        System.out.println("myTime minutes = " + myTime.getMinutes()); // 60 mins
        System.out.println("yourTime minutes = " + yourTime.getMinutes()) ;// 430 mins

        System.out.println("myTime hours = " + myTime.getHours()); // 1 hour(s)
        System.out.println("yourTime hours = " + yourTime.getHours()) ;// 7 hour(s)
    }
    public static String sign (int x){
        if ( x > 0){
            return  "POSITIVE";
        }
        if ( x < 0){
            return  "NEGATIVE";
        }
            return "ZERO";
    }

}
