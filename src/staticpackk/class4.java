package staticpackk;//10 video from kishan sir java

public class class4 {

	void display()
	{
	String s1=new String("java");
	System.out.println(s1);
	System.out.println(s1.concat(" is awwesome"));
	System.out.println(s1);
	System.out.println("___________");
	
	
	StringBuffer sb1=new StringBuffer("java");
	System.out.println(sb1);
    System.out.println(sb1.append("is awesome"));
    //append is same as concat but is used in buffer and builder String
    System.out.println(sb1);
    System.out.println("______");
    
    String s2= new String("java");
    StringBuffer sb2= new StringBuffer("java");
    System.out.println("String class equals "+s1.equals(s2));
    System.out.println("StringBuffer class equals "+sb1.equals(sb2));
    System.out.println(sb1);
    System.out.println(sb2);
    System.out.println("StrinBuilder class Builder"+sb1.equals(sb2));
    System.out.println("___________");
    
    StringBuffer sb4= new StringBuffer();
    System.out.println("default capacity"+sb4.capacity());
    sb4.append("ooooaoaoaaoaaoao");	
}
public static void main(String[] args) {
	new class4().display();
	
}
}
