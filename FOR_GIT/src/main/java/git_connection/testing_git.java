package git_connection;

import java.util.Scanner;

public class testing_git {
	public static void main(String[] args)
	{
		Scanner sc =new Scanner(System.in);
		int n=sc.nextInt();
		int f=1;
		for(int i=0;i<n;i++) {
			f=f*i;
		}
		System.out.println(f);
	}

}
