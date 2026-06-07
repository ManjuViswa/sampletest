package Interview;

import java.util.Scanner;

public class Sorting 
{
	static void bubbleSort(int ar[])
	{
		for(int i=0;i<ar.length-1;i++)
		{
			for(int j=0;j<ar.length-i-1;j++)
			{
				if(ar[j]>ar[j+1])
				{
					int temp=ar[j];
					ar[j]=ar[j+1];
					ar[j+1]=temp;
				}
			}
		}
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int ar[]=new int[n];
		System.out.println("Enter Array number");
		
		for(int i=0;i<ar.length;i++)
		{
			
			ar[i]=scan.nextInt();
		}
		
		bubbleSort(ar);
		System.out.println("bubble Sorted value:");
		for(int i=0;i<ar.length;i++)
		{
			//System.out.println("bubble Sorted value:");
			System.out.print(ar[i]+" ");
		}
		
	}

	}