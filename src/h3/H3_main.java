package h3;

public class H3_main
{
	public static void main(String[]args) 
	{
		int[][] einheiten = {{50000,20000,10000,5000,2000,1000,500,200,100,50,20,10,5,2,1},{0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}};
		int input = 10005001;
		int c = input;
		while(c>0) 
		{
			for(int i=0;i<15;i++) 
			{
				while(c-einheiten[0][i]>=0) 
				{
					c=c-einheiten[0][i];
					einheiten[1][i]++;
				}
			}
		}
		System.out.print("Der Betrag "+input+" Cent lässt sich in ");
		for(int i=0;i<15;i++) 
		{
			if(einheiten[1][i]!=0) 
			{
				if(i>0) 
				{
					System.out.print(" und ");
				}
				if(einheiten[1][i]==1) 
				{
					String a = Integer.toString(einheiten[1][i])+" "+Integer.toString(einheiten[0][i])+" Cent-Stück";
					System.out.print(a);
				}
				if(einheiten[1][i]>1) 
				{
					String a = Integer.toString(einheiten[1][i])+" "+Integer.toString(einheiten[0][i])+" Cent-Stücke";
					System.out.print(a);
				}
				
			}
		}
		System.out.print("aufteilen.");
	}
}
