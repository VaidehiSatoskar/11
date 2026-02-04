import java.util.*;

class SpaceTriangle{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of rows:");
		int R=sc.nextInt();
		for(int i=1;i<=R;i++){
			for(int j=1;j<=i-1;j++){
				System.out.print("\t");
			}
			char ch=(char)(R+64);
			for(int k=1;k<=R+1-i;k++){
				System.out.print(ch + "\t");
				ch--;
			}
			System.out.println();
		}
	}
}
