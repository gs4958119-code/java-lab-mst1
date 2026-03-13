package hospital;

import java.util.HashSet;
import java.util.Scanner;
public class Service extends Patient {
    String add;
 public Service(){
    add="Not yet";
 }
    public void addpatient(){
        this.add="Admitted";
    // System.out.println("Patient admitted");
    }
    public void search(HashSet<Integer>b){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the id of the patient: ");
    int id=sc.nextInt();
    if(b.contains(id)){

    System.out.println("Patient exist");
    
    displaypatient();
    }
    else{
        System.out.println("Patient not exists");
    }
    sc.close();
    }
    public void displaypatient(){
        System.out.println("Name: "+this.name);
        System.out.println("Id: "+this.id);
        System.out.println("Age: "+this.age);
        System.out.println("Disease: "+this.disease);
        System.out.println("Status: "+this.add);
    }

}
