import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.print("Shkruaj numrin e parë: ");
        double num1 = reader.nextDouble();

        System.out.print("Shkruaj numrin e dytë: ");
        double num2 = reader.nextDouble();

        System.out.print("Zgjidh veprimin (+, -, *, /): ");
        char operator = reader.next().charAt(0);

        double result;

        switch (operator) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Gabim: Pjesëtimi me zero nuk lejohet!");
                    return;
                }
                break;
            default:
                System.out.println("Operatori është i gabuar!");
                return;
        }

        System.out.printf("%.2f %c %.2f = %.2f%n", num1, operator, num2, result);
        reader.close();
    }
}