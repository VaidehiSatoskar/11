import java.util.*;

class SpaceTriangle{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no of rows");
		int R=sc.nextInt();
		for(int i=1;i<=R;i++){
			for(int j=i;j<R;j++){
				System.out.print("\t");
			}
			for(int k=1;k<=i;k++){
				System.out.print(k + "\t");
			}
			System.out.println();
		}
	}
}
