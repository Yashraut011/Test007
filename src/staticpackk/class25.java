// video 14 io stream 
package staticpackk;
import java.io.FileOutputStream;
import java.io.FileInputStream;


public class class25 {
	
	void fileoperation()throws Exception 
	{
		FileInputStream fis= new FileInputStream("D:\\FSJD\\kishan sir\\file1.txt");
		System.out.println("connection created");
		int i;
		while ((i=fis.read())!=-1)
{ 
	System.out.println((char)i);
}
     fis.close();
    System.out.println("connection closed");
	}
	
    void fileoperation2()throws Exception 
{
    FileOutputStream fos=new FileOutputStream("D:\\FSJD\\kishan sir\file2.txt");
    		
    String s=("java is awesome");
    System.out.println("connection created ");
    fos.write(s.getBytes());
    System.out.println("data written");
    fos.close();   
}
    void fileoperation3() throws Exception
 {
	 FileInputStream fis=new FileInputStream("D:\\FSJD\\kishan sir\\bird.jpg");
     FileOutputStream fos=new FileOutputStream("D:\\FSJD\\kishan sir\\bird2.jpg");
     int i;
     while ((i=fis.read())!=-1)
     {
    	 fos.write(i);
     }
     System.out.println("file copied");
     fis.close(); 
     fos.close();
 }
 public static void main(String[] args) throws Exception
 {
	 class25 aobj=new class25();
	 aobj.fileoperation();
	 aobj.fileoperation2();
	 aobj.fileoperation3();
}
     }
 

