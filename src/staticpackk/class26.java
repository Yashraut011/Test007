//video 15  35 page number 
// bytestream charstream bufferin, bu out, bu read,buff write
package staticpackk;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.DataOutputStream;
import java.io.DataInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;



public class class26 {
void fileoperations1()throws Exception
{
	BufferedInputStream bis= new BufferedInputStream(new FileInputs());
	BufferedOutputStream bos= new BufferedOutputStream(new FileInputs());
	System.out.println("connection is created ");
	int i;
	while (i=bis.read())!=-1);
	{
		bos.write(i);
	}
	System.out.println("conn closed");
	bis.close();
	bos.close();
}
void fileoperation2() throws Exception 
{
	BufferedReader br=new BufferedReader(file.Reader(""));
	BufferedWriter bw= new BufferedWriter(new.fileWriter(""));
	System.out.println(" connection created");
	int i;
	while(i=br.read()!=-1)
{
	bw.write(i);
}
    System.out.println("conn closed");
    br.close();bw.close();
    } 
        
    void fileoperation3() throws Exception
    {
    	DataOutputStream dos = new DataOutputStream(new fileoutPutstream());
    	System.out.println("connection created");
    	dos.writeInt(1000);
        dos.writeBoolean(true);
        dos.writeInt(9000);
        System.out.println("Data Written");
        dos.close();
        DataInputStream dis= new DataInputStream(new fileInputStream(""));
        System.out.println(dis.readInt());
        System.out.println(dis.readInt());
        dis.close();
    }
    public static void main(String[] args) throws Exception
    {
		class26 aobj=new class26();
		aobj.fileoperations1();
	}
      
}
	

