import java.util.ArrayList;
import java.util.*;

public class student_record_manager {
    static void main(String[] args)
    {


        Scanner sc=new Scanner(System.in);
        ArrayList<String> students = new ArrayList<>();

        System.out.print("Enter 1st student: ");
        students.add(sc.nextLine());

        System.out.print("Enter 2nd student: ");
        students.add(sc.nextLine());

        System.out.println("\nStudents: " + students);

        System.out.print("\nEnter name to search: ");
        String search= sc.nextLine();

        if(students.contains(search)){
            System.out.println("Student Found");
    }else{
            System.out.println("Student Not Found");
    }

        System.out.println("\nEnter number to update(0 or 1):");
        int number=sc.nextInt();


        System.out.println("Enter new name:");
        String newName=sc.nextLine();

        students.set(number,newName);

        System.out.println("After update: " + students);

        System.out.println("\nEnter name to delete: ");
        String deleteName=sc.nextLine();


        students.remove(deleteName);

        System.out.println("After Delete: " + students);

    }
}
