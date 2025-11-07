class Vegetable{ 
 public Vegetable() { 
  System.out.println("Vegetable()"); 
 } 
 public Vegetable(int price) { 
  System.out.println("Vegetable()"+price); 
 } 
 public Vegetable(double qty) { 
  System.out.println("Vegetable()"+qty); 
 } 
} 
class Cucumber extends Vegetable{ 
 public Cucumber() { 
  super(2.5); 
  System.out.println("Cucumber()"); 
 } 
 public static void main(String[] args) { 
  Cucumber c=new Cucumber(); 
 } 
} 