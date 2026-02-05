import java.util.Scanner;

public class Main{
    static Scanner input = new Scanner(System.in);
    static void main() {
        double f = getFahr();
        double c = conversion(f);
        System.out.println("Celsius: " + c);


    }
    static double getFahr(){
        System.out.println("What is the fahrenheit? ");
        return input.nextDouble();
    }
    static double conversion(double f){
        return (f - 32.0) * 5.0/9.0;
    }
}
