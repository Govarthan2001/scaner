package Test;

import java.util.Scanner;

public class Scannerclass {
	
	public static void main(String [] args)
	{
		Scanner scn = new Scanner(System.in);
		System.out.println("Choose any Options ");
		System.out.println("1 Amstoring Number");
		System.out.println("2 Prime Number");
		System.out.println("3 disOrder Number");
		System.out.println("4 fibo Number");
		System.out.println("5 Rep Char");
		System.out.print("Choose Any Number : ");
		Integer opt = scn.nextInt();
		sampleprog sp = new sampleprog();
		if(opt == 1)
		{
			sp.amstro();
		}
		else if(opt == 2)
		{
			sp.prime();
		}
		else if(opt == 3)
		{
			sp.assdis();
		}
		else if(opt == 4)
		{
			sp.fibo();
		}
		else if(opt == 5)
		{
			sp.repChar();
		}
		else if(opt == 0)
		{
			System.out.println("Exit..");
			scn.close();
		}
		else
		{
			System.out.println("Enter Valid Option..!");
		}
	}

}


class sampleprog {
	Scanner scn = new Scanner(System.in);
	public void amstro() 
	{
		System.out.print("Enter Number: ");
		Integer amNumber = scn.nextInt();
		
		int org = amNumber;
		int temp = amNumber;
		int count = 0;
		int result = 0;
		
		while(amNumber !=0 )
		{
			count++;
			amNumber = amNumber/10;
		}
		while(temp != 0)
		{
			int rem=temp%10;
			int power = 1;
			for(int i=0;i<count;i++)
			{
				power=power*rem; 
			}
			result = result+power;
			temp = temp/10;
		}
		
		if(org == result)
		{
			System.out.println("Amstoring Number");
		}
		else
		{
			System.out.println("not a Amstoring Number");
		}
			
	}
	
	public void prime()
	{
		System.out.print("Enter Number: ");
		Integer prm = scn.nextInt();
		boolean isPrime = true;
		for(int i=2;i<prm;i++)
		{
			if(prm%i == 0)
			{
				isPrime = false; 
			}
		}
		if(isPrime == true)
		{
			System.out.println("Prime");
		}
		else
		{
			System.out.println("Not Prime");
		}
	}
	
	public void assdis()
	{
		System.out.println("please Enter the size of the array :");
		int size = scn.nextInt();
		System.out.println("Enter"+size+"element");
		int[]num = new int[size];
		for(int i=0;i<size;i++)
		{
			num[i] = scn.nextInt();
		}
		int temp = 0;
		for(int i=0;i<num.length;i++)
		{
			for(int j=i+1;j<num.length;j++)
			{
				if(num[i]<num[j])
				{
					temp = num[i];
					num[i] = num[j];
					num[j] = temp;
				}
			}
			System.out.print(num[i]+" ");
		}
		System.out.println(num[1]);
	}
	
	public void fibo() {
		System.out.print("Please Enter Any Number : ");
		int num = scn.nextInt();
		int t = 0;
		int t1 = 1;
		int temp = 0;
		
		for(int i=0;i<=num;i++)
		{
			temp =t+t1;
			System.out.println(t);
			t = t1;
			t1 = temp;
		}
		
	}
	public void repChar() {
		System.out.print("Enter Any String : ");
		String str = scn.nextLine();
		char[]ch = str.toCharArray();
		for(int i=0;i<ch.length;i++)
		{
			int count = 0;
			for(int j=i+1;j<ch.length;j++)
			{
				if(ch[i] == ch[j])
				{
					count++;
					ch[j] = '#';
				}
			}
			if(count>0 && ch[i]!='#')
			{
				System.out.println(ch[i]);
			}
		}
	}
}
