package hospital;



public class Patient {
   String name;
     int age;
    int id;
    String disease;
   
   public  Patient(){
      name="";
      age=0;
      id=0;
      disease="";
     }
    public  void details(String name,int age,int id,String disease){
      
      if(this.age<0 || this.age>120){
        throw new ArithmeticException("Age is less than 0");
      }
      else{
        this.name=name;
    this.age=age;
    this.id=id;
    this.disease=disease;
}
    }
    public void  display(){
        System.out.println("Name: "+this.name);
        System.out.println("Id: "+this.id);
        System.out.println("Age: "+this.age);
        System.out.println("Disease: "+this.disease);

    }

}
