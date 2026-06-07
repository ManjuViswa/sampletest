package String;

public class Palindrome {

	public static void main(String[] args)
	{
		String Word1="ABBA";
		String Word2="";
		for(int i=Word1.length()-1;i>=0;i--)
		{
			Word2=Word2+Word1.charAt(i);
		}
			System.out.println("Word1 is:"+Word1);
			System.out.println("Word2 is:"+Word2);
			if(Word1.equals(Word2))
			{
				System.out.println("Given Word is Palindrome");
			} else
			{
				System.out.println("Given Word is not palindrome");
			}
	}
}
