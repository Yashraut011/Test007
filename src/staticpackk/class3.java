package staticpackk;

public class class3 {

	public static void main(String[] args) {
	   // new class3().meth1();
	    new class3().meth2();
	    
	}
		        void meth1()
		          {
        			String s1="java";
					String s2= new String ("java");
					String s3="java";
					String s4=new String("java");
							
			        System.out.println(s1.equals(s2));				
					System.out.println(s1==s2);				
					System.out.println(s1.equals(s3));				
					System.out.println(s1==s3);				
					System.out.println(s2.equals(s4));				
					System.out.println(s2==s4);				
					System.out.println(s3.equals(s4));				
					System.out.println(s3==s4);	
		          }
		        void meth3()
		        {
		        	String s1="java";
		        	String s2= new String("java");
		        	String s3 = "java";
		        	String s4 = new String("java");
		  System.out.println(s1.equals(s2));
		  System.out.println(s1==s2);
		  System.out.println(s1.equals(s3));
		  System.out.println(s1==s3);
		  System.out.println(s2.equals(s4));
		  System.out.println(s2==s4);
		  System.out.println(s3.equals(s4));
		  System.out.println(s3==s4);

		     }
		    void meth2()
		     {
		    	String s1="java";
		    	System.out.println(s1.concat(" is awesome"));
		    	String s2="java is awesome";
		    	System.out.println(s2.length());
		    	System.out.println(s2.charAt(2));
		    	System.out.println(s2.startsWith(s1));
		    	System.out.println(s1.equals(s2.substring(0,4)));
		    	System.out.println(s2.substring(8));
		    	System.out.println(s2.substring(11,13));
		    }
		    
		
		   
	}

