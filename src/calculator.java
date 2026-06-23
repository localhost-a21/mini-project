import java.util.*;

public class calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter 1st number:");
        int a = sc.nextInt();
        System.out.print("Enter 2nd number:");
        int b = sc.nextInt();

        System.out.println("1.Add");
        System.out.println("2.Sub");
        System.out.println("3.Mul");
        System.out.println("4.Div");
        System.out.println("5.Mod");

        System.out.println("Enter choice");
        int choice = sc.nextInt();

        switch(choice){
            case 1: System.out.println(a + b);
            break;

            case 2: System.out.println(a - b);
                break;

            case 3: System.out.println(a * b);
                break;

            case 4: System.out.println(a / b);
                break;

            case 5: System.out.println(a % b);
                break;

            default:System.out.println("Invalid choice");
        }

    }

}
