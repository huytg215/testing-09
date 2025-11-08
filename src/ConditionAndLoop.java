import java.util.Scanner;

public class ConditionAndLoop {
    public static void main(String[] args) {
        Scanner scanner1 = new Scanner(System.in);
        System.out.print("Enter number1: ");
        float number1 = scanner1.nextFloat();

//        Scanner scanner2 = new Scanner(System.in);
//        System.out.print("Enter number2: ");
//        int number2 = scanner1.nextInt();
//
//        Scanner scanner3 = new Scanner(System.in);
//        System.out.print("Enter number3: ");
//        int number3 = scanner1.nextInt();
//
//        int max = number1 ;
//
//        if (number1 >= number2 && number1 >= number3) {
//            max = number1;
//        } else if (number2 >= number1 && number2 >= number3) {
//            max = number2;
//        } else {
//            max = number3;
//        }
//        System.out.println("The maximum number is " + max);
        int total = 0;
        if(number1 <= 1){
           total = (int) (number1 * 15000);
        }
        else {
            total = (int) (15000 + ((number1 - 1) * 12000));
        }

        System.out.println("Tổng tiền taxi là: " + total + " VND");
    }
}
