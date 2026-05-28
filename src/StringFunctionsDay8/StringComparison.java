package StringFunctionsDay8;

public class StringComparison {

	public static void main(String[] args) {
/*
 * String comparison 
 * 1)== equals) 
 * 2) String s="welcome" 
 * String s=new String("welcome");
 */
		// case 1
		/*
		 * String s1="welcome"; String s2="welcome";
		 * 
		 * System.out.println(s1==s2); System.out.println(s1.equals(s2));
		 */

		// case 2
		/*
		 * String s1=new String("welcome"); String s2=new String("welcome");
		 * 
		 * System.out.println(s1); System.out.println(s2);
		 * 
		 * System.out.println(s1==s2);//false //used to compare the objects
		 * System.out.println(s1.equals(s2));//true // used to compare the values of
		 * object
		 */

		// case 3
		/*
		 * String s1="welcome"; String s2=new String("welcome");
		 * System.out.println(s1==s2);//false System.out.println(s1.equals(s2));//true
		 */

		// case 4

		String s1 = "abc";
		String s2 = new String("abc");
		String s3=s2;
		
		System.out.println(s1 == s2);// false
		System.out.println(s1.equals(s2));// true
		System.out.println(s2 == s3);// true //bcoz objects are same/equal
		System.out.println(s2.equals(s3));// true //bcoz values are same
		System.out.println(s1==s3);//false //bcoz compare the values of s1 and s3
		System.out.println(s1.equals(s3));//true //bcoz compare the values of s1 and s3
		

	}

}
