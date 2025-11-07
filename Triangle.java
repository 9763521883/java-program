class Tri{
    
    void area(int b){
        System.out.println(b);
    }
   
}
class Tr extends  Tri{
    void area(String at){
        System.out.println(at);
    }
}
public class Triangle {
    public static void main(String[] args) {
       Tr t1 = new Tr();
       t1.area("String");
       t1.area(5);
        
    }
}
