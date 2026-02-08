import java.util.*;
class Pattern5{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		for(int i=1;i<=rows;i++){
			int val = 1;
			for(int s=1;s<=rows-i;s++){
				System.out.print("\t");
			}
			for(int j=1;j<=i*2-1;j++){
				System.out.print(val+"\t");
				val++;
			}
		System.out.println();
		}
	}
}
