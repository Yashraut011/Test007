//give an "out" String length 4 such as "<<>>" ans=d a word ,return 
//a new String where the word ,return a new String where the 
//word is in the middle of the string eg: <<word>>
//video 10 
package staticpackk;

public class class7 {
	public String MakeoutWord(String out, String word)
	{
		return out.substring(0,2)+ word+ out. substring (2,4);
	}
	public static void main(String[] args) {
			class7 aobj=new class7();
	
			String result= aobj.MakeoutWord("<<>>","kishan");
			System.out.println(result);//<<kishan>>
		}
	}

