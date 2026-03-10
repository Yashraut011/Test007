package staticpackk;  //video 9 kishan sir java


public class class2 {
   void display()
   {
	   System.out.println("differnt ways of creating String");
	   String s1="java";
	   String s2= new String("java");
	   char c[]= {'J','A','V','A'};
	   String s3= new String(c);
	   String s4= new String(c,2,2);
	   
	   System.out.println(s1);
	   System.out.println(s2);
	   System.out.println(s3);
	   System.out.println(s4);
	   
   }   
	   void meth1()
	   {
		   String s1="java";
		   System.out.println("before concating s1==>"+s1);
		   System.out.println("After concatenation: " + s1.concat(" is awesome"));
		   s1=s1.concat("is awesome");
	   }
		   public static void main(String[] args) {
			   class2 aobj=new class2();
			   aobj.display();
			   System.out.println("_________");
			   aobj.meth1();
			   
		   
	   }
	   
   }

