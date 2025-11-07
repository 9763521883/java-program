class Person {
    String nm ="Narasgonda";
    
    void show(String name){
       nm = name;
     
       System.out.println("Name is : "+name);
    }
}

public class PersonMain{
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.show("Aakash");
        
    }
}
