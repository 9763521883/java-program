public class Day2_1 {
    String name = "Krishna";
    int age = 25;
    public void display(){
        String name = "Vishnu";
        int age = 22;
        System.out.println("Name: "+name);
        System.out.println("age: "+age);
        System.out.println("Name: "+this.name);
        System.out.println("age: "+this.age);
    }
    public static void main(String[] args) {
        Day2 d=new Day2();
        d.display();
    }}