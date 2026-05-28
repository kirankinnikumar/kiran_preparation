package StringFunctionsDay8;

import java.util.Arrays;

public class StringFunction {

	public static void main(String[] args) {
		
		/*
		 mainly used string methods 
		  length()
		  concat()
		  charAt()
		  contains()
		  trim()
		  equals() , equalsIgnorecase()
		  replace()
		  subString()
		  toUppercase(), toLowercase()
		  split()
		 */
		
		//two ways of declaring the string variable
		String s="Kiran";
		//String w=new String("Welcome");
		
		//length() -find length of an array
		System.out.println(s.length());
		System.out.println("KIRAN".length());
		
		//concat() - joining strings
		String s1="abcd ";
		String s2="can ";
		String s3="Automate";
		System.out.println(s1+s2+s3);//using + operator
		System.out.println(s1.concat(s2));//using concat method
		System.out.println(s1.concat(s2).concat(s3));//using concat method
		System.out.println("welcome"+" to java");//Directly specify the string values
		System.out.println("welcome".concat(" to java"));//Directly specify the string values
		
		//trim() - remove the spaces right and left side
		String w="  Welcome  ";
		System.out.println(w.length());// lenght of the string before trim()=11
		System.out.println(w.trim().length());//length of the string after trim()=7

		//charAt() - return the character from the string based on the index number
		//index starts from 0
		String z="Meghan";
		System.out.println(z.charAt(0));//M
		System.out.println(z.charAt(4));//a
		
		//contains() - it will return true or false if a char is part of string (should match the upper-case also)
		System.out.println(z.contains("m"));//False 
		System.out.println(z.contains("M"));//true
		System.out.println(z.contains("gha"));//true
		System.out.println(z.contains("Mgh"));//false
		
		//equals() , equalsIgnorecase() - compare two strings
		s1="India";
		s2="India";
		s3="india";
		System.out.println("equals "+s1.equals(s2));//true
		System.out.println("equals "+s1.equals(s3));//false
		System.out.println("equalsIgnorecase() "+s1.equalsIgnoreCase(s3));//true it will ignore the case sensitive
		
		//replace() - replace single/multiple (sequence) of characters in a string
		s="Welcome to the kiran java practicer java ";
		System.out.println(s.replace('e', 'X'));// replace all the e with X character in the string s
		//output WXlcomX to thX kiran java practicXr
		System.out.println(s.replace("java", "selenium"));//replace string
		
		
		//subString() - it will extract the substring from the main string
		//startingIndex=0 (smiler to array and string indexing)
		//endingIndex=1 (why means to get the string upto this but not included the last index)
		// 01234567 (Starting indexing)
		s="Selenium";
		// 12345678  (Ending indexing)
		System.out.println(s.substring(1,5));//elen (will get the values form index 1 upto 5 excluding 5 index)
		System.out.println(s.substring(4,7));//niu
		
		//toUppercase() , toLowercase() 
		s="Welcome";
		System.out.println(s.toLowerCase());//welcome
		System.out.println(s.toUpperCase());//WELCOME
		
		
		//split() - split the string into multiple parts based on the delimeter
		//* % ^ & ( ) - you cannot use as delimeter
		
		s="abc@gmail.com";
		System.out.println(s.substring(0,3));//abc 
		//what if the name changes to more that 3 chars to over come that will go for split function
		String a[]=s.split("@");//returns String array type of data
		System.out.println(a[0]);//abc
		System.out.println(a[1]);//gmail.com
		System.out.println(Arrays.toString(a));//[abc, gmail.com]
		
		//example 1
		String amount ="$1,24,00";
		//replace $ with nothing
		System.out.println(amount.replace("$",""));//1,24,00
		//replace $ and , with nothing in a single line
		System.out.println(amount.replace("$","").replace(",",""));//12400
		//example 2
		s="abc,123@xyz"; //abc  123  xyz
		String arr1[]=s.split(",");
		System.out.println(Arrays.toString(arr1));//[abc, 123@xyz] read string from an array
		String arr2[]=arr1[1].split("@");
		System.out.println(Arrays.toString(arr2));//[123, xyz]
		System.out.println(arr1[0]);//abc
		System.out.println(arr2[0]);//123
		System.out.println(arr2[1]);//xyz
		
		//example 3
		s="abc 132 xyz";
		String aar[]=s.split(" ");
		System.out.println(Arrays.toString(aar)); //[abc, 132, xyz]
		
		//example 4 
		s="john kenedy kiron";
		//find john is part of stirng or not
		System.out.println(s.contains("john"));//true matching because the characters are same
		System.out.println(s.contains("JOHN"));//false since it's in upper case
		
		System.out.println(s.replace("j", "J").contains("John"));//true
		System.out.println(s.toLowerCase().contains("john"));//true
		System.out.println(s.toUpperCase().contains("JOHN"));//true
		
	}
	
}
