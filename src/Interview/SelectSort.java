package Interview;

public class SelectSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    int arr[]= {8,5,3,7,6,7,2};
    selectionSort(arr);
    for(int i:arr)
    {
    	//System.out.println("Selection Sorted value:");
    	System.out.print(i);
    }
	}

	private static void selectionSort(int[] arr) {
		// TODO Auto-generated method stub
		for(int i=0;i<arr.length-1;i++)
		{
			int min=i;
					for(int j=i+1;j<arr.length;j++)
					{
						if(arr[min]>arr[j])
						{
						min=j;
					}
					}
					int temp= arr[i];
					arr[i]=arr[min];
					arr[min]=temp;
	
		}
		
		 
	}
}

	