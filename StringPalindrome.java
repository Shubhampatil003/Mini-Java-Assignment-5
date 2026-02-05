import java.util.Scanner;

public class StringPalindrome {

	public static void main(String[] args) { 
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter String :");
			String str=sc.next();
			String str1="";
			for(int i=str.length()-1;i>=0;i--) {
				str1+=str.charAt(i);
			}
			if(str1.equals(str))
				System.out.println("String is Palindrome !! ");
			else
				System.out.println("String is Not Palindrome !! ");		

	}

}
