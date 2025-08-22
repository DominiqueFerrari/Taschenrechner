import java.util.Scanner;
public class Taschenrechner {
  public static void main(String[] args) {
    double num1, num2;

    Scanner sc= new Scanner(System.in);

    System.out.println("MENU: ");
    System.out.println("1. ADDITION");
    System.out.println("2. SUBTRAKTION");
    System.out.println("3. MULTIPLIKATION");
    System.out.println("4. DIVISION");
    System.out.println("Bitte Auswahl eingeben");
    int op= sc.nextInt();

    System.out.println("Zwei Zahlen eingeben: ");
    num1 = sc.nextDouble();
    num2 = sc.nextDouble();

    

    double o=0;

      switch(op){
        case 1:
        o = num1 + num2;
        break;
        case 2:
        o = num1 - num2;
        break;
        case 3:
        o = num1 * num2;
        break;
        case 4:
        if (num2==0){
            System.out.println("Math Error");
            return;
        }
        else {
            o = num1 /num2;
        }
        break;
        default:
        System.out.println("Falsche Eingabe");
    }
    System.out.println("The final result: ");
    System.out.println(num1 + " " + op + " "+ num2 + " " + "=" + o );
    
}
}
