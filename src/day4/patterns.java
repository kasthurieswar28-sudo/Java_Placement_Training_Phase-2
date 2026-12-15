package day4;
import java.util.Scanner;
public class patterns {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter the size ");
		int a=sc.nextInt();
		//String s=sc.next();
		// 1
		
//		for(int i=1;i<=a;i++) {
//			for(int j=1;j<=a;j++) {
//				System.out.print(i+" ");
//			}
//			System.out.println();
//		}
		
		
		
		// 2
		
//		for(int i=1;i<=a;i++) {
//			for(int j=1;j<=a;j++) {
//				System.out.print(j+" ");
//			}
//			System.out.println();
//		}
		
		
		// 3
		
		for(int i=1;i<=a;i++) {
			for(int j=1;j<=a;j++) {
				System.out.print((char)+(i+64)+" ");
			}
			System.out.println();
		}
		
		
		// 4
		
//		for(int i=1;i<=a;i++) {
//			for(int j=1;j<=a;j++) {
//				System.out.print((char)+(j+64)+" ");
//			}
//			System.out.println();
//	}
		
		// 5
//		for(int i=1;i<=a;i++) {
//			for(int j=1;j<=a;j++) {
//				System.out.print((char)+(i+96)+" ");
//			}
//			System.out.println();
//		}
		
		
		//6 
		
//		for(int i=1;i<=a;i++) {
//			for(int j=1;j<=a;j++) {
//				System.out.print((char)+(j+96)+" ");
//			}
//			System.out.println();
//		}
		
		
         //7

//		char[] arr=s.toCharArray();
//		for(int i=0;i<=arr.length;i++) {
//      		for(int j=0;j<=arr.length;j++) {
//      			System.out.println(arr[j]+" ");
//      		}
//      		System.out.println();
//		}
		
		
		//8 

		// for(int i=1;i<=a;i++) {
		// 	for(int j=1;j<=i;j++) {
		// 		System.out.print(i+" ");
		// 	}
		// 	System.out.println();
		// }
		
		
		//9
		
	// 	for(int i=a;i>=1;i--) {
	// 	  for(int j=a;j>=i;j--) {
	// 		System.out.print(i+" ");
	// 	}
	// 	System.out.println();
	// }
		
		//10 
		
// 		for(int i=1;i<=a;i++) {
// 		  for(int j=a;j>=i;j--) {
// 			System.out.print(i+" ");
// 		}
// 		System.out.println();
// }
	}

}
