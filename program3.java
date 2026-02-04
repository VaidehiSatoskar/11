import java.util.*;

class SpaceTriangle{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no of rows");
		int R=sc.nextInt();
		for(int i=R;i>=1;i--){
			for(int j=1;j<i;j++){
				System.out.print("\t");
			}
			for(int k=i;k<=R;k++){
				System.out.print((char)('A'+k-1) + "\t");
			}
			System.out.println();
		}
	}
}
