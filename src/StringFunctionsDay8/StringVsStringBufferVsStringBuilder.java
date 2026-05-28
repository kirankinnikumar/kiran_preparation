package StringFunctionsDay8;

public class StringVsStringBufferVsStringBuilder {

	public static void main(String[] args) {
		/*
		Sting - immutable , cannot change
		StringBuffer - mutable , can change 
		StringBuilder - mutable , can change
		
		only string is immutable in java all other things are mutable in java
		*/
		
		/*
		immutable - we cannot change (string is an immutable object)
		1. we cannot change the existing variable, you should use different variable to store some value then use that.
		2. directly you cannot change the existing variable
		*/
		/*
		mutable - we can change (stringBuffer and stringBuilder are the mutable object)
		1. after doing some operation on that variable that will get change instantly
		*/

		//String - immutable
		
		String s="welcome";
		s.concat("to Java");
		System.out.println(s); // welcome after doing concatenation also i am getting the initial value hence it's immutable(not changeable)
		
		
		StringBuilder s1=new StringBuilder("Builder is working");
		//concatenation method in StringBuilder is append
		s1.append("in Java practice");
		System.out.println(s1);//Builder is workingin Java practice , able to change the origin value and getting the updated value after doing concat which means it's mutable in nature (changeable)
		

	}

}
