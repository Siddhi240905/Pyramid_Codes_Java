import java.util.*;
class Pattern12{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		for(int i=1;i<=rows;i++){
			for(int s=1;s<=i-1;s++){
				System.out.print("\t");
			}
			for(int j=1;j<=(rows-i)*2+1;j++){
				System.out.print((char)('A'+rows-i)+"\t");
			}
		System.out.println();
		}
	}
}
