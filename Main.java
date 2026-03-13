import java.util.HashSet;
import java.util.Scanner;

import hospital.*;
public class Main {
    public static void main(String[] args) {
       HashSet<Integer>b=new HashSet<>();
      
       Scanner sc=new Scanner(System.in);

       Service patient=new Service();
       System.out.print("ENTER Patient Name: ");
       String name=sc.nextLine();
       System.out.print("Enter the age: ");
       int age=sc.nextInt();
 System.out.print("Enter the id: ");
 int id=sc.nextInt();
 b.add(id);
 sc.nextLine();
 System.out.print("Enter disease: ");
 String disease=sc.nextLine();
patient.details(name, age, id, disease);
System.out.println();
System.out.println("Patient Details: ");
patient.display();
System.out.println();
System.out.println("Patient Admit status: ");
//patient.addpatient();
patient.displaypatient();
System.out.println();
System.out.println();
patient.search(b);
sc.close();
    }
}
