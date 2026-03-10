package staticpackk;

public class class1 {
  static int a=0;
  int b=0;
  
  class1()
  {
	  a++;
	  b++;
	  System.out.println("static variable"+ a);
	  System.out.println("inatance variable"+b);
	  System.out.println("____________");
  }
  void display()
  {
	  System.out.println("*****Accessing static variable *****");
      System.out.println(class1.a);
      System.out.println(a);
      System.out.println(new class1().a);
  }
  
  public static void main(String[] args) 
  {
	new class1();
	new class1();
	new class1();
	System.out.println("##################");
    new class1().display();
    
  }
  }
