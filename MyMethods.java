//NAYAB 231980059//
import java.util.Scanner;
public class MyMethods{
	public static char getCharacter()
	{
		Scanner input = new Scanner (System.in);
		System.out.println("Enter a character to know is it vowel or not");
		char c = input.next().charAt(0);
		return c;
	}
	public static boolean isVowel(char ch)
	{
	  
     if(ch=='a' || ch=='e' || ch=='o' || ch=='u' || ch=='i' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
     {
      return true;
     }
     else
     {
     	return false;
     }
      
	}
	public static String getString()
	{
		Scanner input = new Scanner (System.in);
		System.out.println("Enter a string");
		String str = input.nextLine();
		return str;
	}
	public static void printVowels(String str)
	{   
		int count =0;
		int length = str.length();
		for(int i=0; i<length; i++)
	 {
		char c = str.charAt(i);
		if((isVowel(c)==true))
		{
			count++;
		}
	  }
		System.out.println("The number of vowels in "+ str +" are "+count +"\n");
   }
   public static int getNumber()
   {
   	Scanner input = new Scanner (System.in);
   	System.out.println("Enter a number ");
   	int n = input.nextInt();
   	return n;
   }
   public static int divisorsSum(int n)
	{  
	int sum = 0;
      for(int i=1; i<n ; i++)
      {
      	if(n%i==0)
      	{
      		sum +=i;
      	}
      }
      return sum;
	}	
	public static boolean isDeficient(int number)
	{
		int deficient = divisorsSum(number);
		if(deficient == 1)
		{
			return true;
		}
		else 
		{
			return false;
		}
	}
	public static void printStringDetails(String str)
	{
		int upperCaseCharacters = 0;
		int lowerCaseCharacters = 0;
		int dots = 0;
		int digits = 0;
	 int length = str.length();
	 for(int i=0; i<length; i++)
	 {
	 	char c = str.charAt(i);
      Character.isUpperCase(c);
      Character.isLowerCase(c);
      str.indexOf('.');
      Character.isDigit(c);
      if((Character.isUpperCase(c)==true))
      {
      	upperCaseCharacters++;
      }
      else if(Character.isLowerCase(c) == true)
      {
      	lowerCaseCharacters++;
      }
      else if(Character.isDigit(c)==true)
      {
      	digits++;
      }
      else if((str.indexOf('.'))>-1)
      {
      	dots++;
      }
    }
    System.out.println("The number of upper case characters in "+ str +" is : "+upperCaseCharacters);
    System.out.println("The number of lower case characters in "+ str +" is : "+lowerCaseCharacters);
    System.out.println("The number of digits  in "+ str +" is : "+digits);
    System.out.println("The number of dots in "+ str +" is : "+dots);
   }
	public static void main(String[]args)
	{
	  Scanner input = new Scanner(System.in);

      char c = getCharacter();

      boolean vowel = isVowel(c);

      System.out.println(vowel+"\n");

      String s = getString();

      printVowels(s);

      int num = getNumber();

      int sum = divisorsSum(num);

      System.out.println("The sum of proper divisors of "+ num +" is : "+sum +"\n");
      System.out.println("Enter a number to know is it deficient or not");
      int n = input.nextInt();
      boolean deficient = isDeficient(n);
      System.out.println(deficient+"  Deficient\n");
      String str = getString();
      printStringDetails(str);

}
}