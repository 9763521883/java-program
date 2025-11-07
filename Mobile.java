public class Mobile {
    int price;
    String color;
    public Mobile(int p,String c) {
        price=p;
        color =c;
    }
    public static void main(String[] args) {
        Mobile m1=new Mobile(15000,"Samsung");
        Mobile m2=new Mobile(12000,"Real-Me");
        System.out.println(m1.price);
        System.out.println(m1.color);
        System.out.println(m2.price);
        System.out.println(m2.color);
    }
}