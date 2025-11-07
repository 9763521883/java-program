class Vehicle{ 
 public Vehicle() { 
  System.out.println("vehicle()"); 
 } 
} 
class car extends Vehicle{ 
 public car() { 
  System.out.println("Red"); 
 } 
 public static void main(String[] args) { 
  car c=new car(); 
 } 
} 