package String;

public class Countofvowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String word="Manju";
		int count=0;int countu=0;
		for(int i=0;i<word.length();i++)
		{
			char ch=word.charAt(i);
			switch(ch)
			{
			case 'a'://counta++;break;
			case 'e':
			case  'i':
			case 'o':
			case 'u':count++;
				}
		}
		
		if(count ==0)
			System.out.println("No vowels present");
		else
			System.out.println("vowels present");
		}
		
	}
