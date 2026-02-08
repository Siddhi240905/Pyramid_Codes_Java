import java.util.*;
class Pattern6{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the number of rows : ");
		int rows = sc.nextInt();

		for(int i=1;i<=rows;i++){
			char ch1 = (char)('A');
			char ch2 = (char)('a');
			if(i%2==0){
				for(int s=1;s<=rows-i;s++){
					System.out.print("\t");
				}
				for(int j=1;j<=i*2-1;j++){
					System.out.print(ch2+"\t");
					ch2++;
				}
			}else{
				for(int s=1;s<=rows-i;s++){
					System.out.print("\t");
				}
				for(int j=1;j<=i*2-1;j++){
					System.out.print(ch1+"\t");
					ch1++;
				}
			}
		System.out.println();
		}
	}
}
