import java.util.Scanner;
import java.util.InputMismatchException; // E nevojshme per gabimet

public class Kalkulatori {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.println("First number: ");
            double nr1 = sc.nextDouble();
            
            System.out.println("Choose one operator (+, -, *, /, %, ^): ");
            char operator = sc.next().charAt(0);
            
            System.out.println("Second number: ");
            double nr2 = sc.nextDouble();
            
            double result = 0;
            
            switch (operator) {
                case '+': result = nr1 + nr2; break;
                case '-': result = nr1 - nr2; break;
                case '*': result = nr1 * nr2; break;
                case '/':
                    if (nr2 != 0) result = nr1 / nr2;
                    else { System.out.println("Error: Division by zero"); return; }
                    break;
                case '%':
                    if (nr2 == 0) result = 0;
                    else if (nr1 < nr2) result = nr1;
                    else result = nr1 % nr2;
                    break;
                case '^':
                    result = Math.pow(nr1, nr2);
                    break;
                default:
                    System.out.println("Operator is invalid");
                    return;
            }
            
            System.out.println(nr1 + " " + operator + " " + nr2 + " = " + result);

        } catch (InputMismatchException e) {
            System.out.println("Gabim: Ju lutem shkruani vetem numra!");
        } finally {
            sc.close(); // Mbyllja e scanner-it pavarsisht nese ka gabim apo jo
        }
    }
}