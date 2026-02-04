import java.util.*;

class SpaceTriangle{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of rows:");
		int R=sc.nextInt();
		for(int i=0;i<R;i++){
			for(int s=0;s<i;s++){
				System.out.print("\t");
			}
			if(R%2==0){
				for(int j=i;j<R;j++){
					if(j%2==0){
						System.out.print((65+j)+"\t");
					}else{
						System.out.print((char)(65+j)+"\t");
					}
				}
			}else{
                                for(int j=i;j<R;j++){
                                        if(j%2!=0){
                                                System.out.print((65+j)+"\t");
                                        }else{
                                                System.out.print((char)(65+j)+"\t");
                                        }
                                }
			}
			System.out.println();
		}
	}

}
