import java.util.*

class main{
	public static void main(String[] args){
		Scanner sc=new scanner(input);
		int a,b,big;
		printf("Enter number 1:");
		int a = sc.nextInt();
		printf("Enter number 2:");
		int b = sc.nextInt();
		int big = (a>b)? a:b;
		printf("The biggest number among these numbers:"+ big);
		sc.close();
	}
}