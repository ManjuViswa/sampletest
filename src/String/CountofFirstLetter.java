package String;

public class CountofFirstLetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String Word1="ManjuMani";
		char first=Word1.charAt(0);
		int count=1;
		for(int i=1;i<=Word1.length()-1;i++)
		{
			if(first==Word1.charAt(i))
				count++;
		}
		System.out.println("Count of First Character:"+count);

	}

}
