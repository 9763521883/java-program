public class Demo { 
 static int count=0; 
 int cnt =0;
 public void increment() 
 { 
  cnt++;
  count++; 
 } 
 public static void main(String args[]) 
 { 
  Demo obj1=new Demo(); 
  Demo obj2=new Demo(); 
  obj1.increment(); 
  obj2.increment(); 
  System.out.println("Obj1: count is="+obj1.count); 
  System.out.println("Obj1: cnt is="+obj1.cnt);
  System.out.println("Obj2: count is="+obj2.count); 
   System.out.println("Obj1: cnt is="+obj1.cnt);
 } 
} 