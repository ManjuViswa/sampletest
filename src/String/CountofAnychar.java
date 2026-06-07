package String;

public class CountofAnychar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String word="Manjula";
		char search='a';
		int count=0;
		for(int i=0;i<=word.length()-1;i++)
		{
			if(search ==word.charAt(i))
			count++;
		}
		
		System.out.println("count of "+search+" is:"+count);
	}

}
