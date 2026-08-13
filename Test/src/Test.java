import java.util.Scanner;
public class Test {

	public static void main(String[] args) {
		int fact=1,i ;
		
		System.out.println("enter n value");
		Scanner s= new Scanner(System.in);
		int n =s.nextInt();
		
		for(i=1;i<=n;i++)
		{
	     fact=fact*i;
	 
			
		}
		
			System.out.println("the fact is:"+fact);

	}

}
