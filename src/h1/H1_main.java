package h1;

public class H1_main 
{
	public static void main(String[]args) 
	{
		int myArray[] = {1,2,3,4,5,6,7,8,9,11,12,13,14,15};
		int a = myArray.length;
		int zwischenArray[]=new int[a];
		for(int i=0;i<a;i++) 
		{
			zwischenArray[i]=myArray[i];
		}
		for(int j=0;j<a;j++) 
		{
			myArray[j]=zwischenArray[a-1-j];
		}
		
		for(int j=0;j<a;j++) 
		{
			System.out.println("myArray["+j+"]="+myArray[j]);
		}
	}
}
