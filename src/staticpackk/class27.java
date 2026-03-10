//   video 15  serialization & sencroniazation 27+28+29 
// 

package staticpackk;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;

public class class27 {
	
	public static void main(String[] args) throws Exception
	{
		
		Class27 aobj1= new class27();
		class28 bobj2= new class28();
		ObjectOutputStream os= new OnjectOutputStream(new outputstream("data.ser"))
	    System.out.println("conn creaated ");
	    os.writeObject(aobj1);
	    os.writeObject(bobj2);
	    System.out.println("object haas serializable ");
	    ObjectInputStream ois=new ObjectInputStream(new FileInputStream("location"));
	    class28 bobj2=new class28();
	    class29 aobj2=new class29();
	    System.out.println(aobj2.a+" "+aobj2.b);
	    System.out.println(bonj2.x"  "+bobj2.y);
	    
	
	}
	
	

}
