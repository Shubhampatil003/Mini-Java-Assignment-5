import java.util.Scanner;

public class CountVowels {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String : ");
		String str=sc.nextLine();
		int vowel=0,con=0;
		for(int i=0;i<str.length();i++) {
			char ch=Character.toLowerCase(str.charAt(i));
		if(ch>='a' && ch<='z')	
			if(ch=='a'|| ch=='e' || ch=='i' || ch=='o' || ch=='u')
				vowel++;
			else
				con++;
			
		}
		System.out.println("Number of Vowels in a String is : " + vowel);
		System.out.println("Number of consonants in a String is : " + con);

	}

}
