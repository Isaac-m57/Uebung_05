package h2;

public class H2_main
{
	public static void main(String[]args) 
	{
		int n = 1000;
		int digits = 0;
		int[] a = new int[9];
		digits = Integer.toString(n).length();
		String d=Integer.toString(n);
		for(int i=0;i<9;i++) 
		{
			if(i<digits) 
			{
				a[(8-digits+i+1)]=d.charAt(i) - '0';
			}
		}
		for(int i=0;i<9;i++) 
		{
			System.out.print(a[i]+" ");
		}
		System.out.println("digits = "+digits);
	}
}
