package day2;

import java.util.Arrays;

public class Two_Pointers_Problems {
	public static void main(String[] args) {
		
		// count numbers//
		
//	int [] nums= {8,3,5,3,9,3};
//	long count=Arrays.stream(nums).filter(x->x==3).count();
//	System.out.println(count);
		
		
		//reverse a array//
		
//		int [] arr= {10,20,30,40,50};
//		int left=0;
//		int right=arr.length-1;
//		while(left<right) {
//			int temp=arr[left];
//			 arr[left]=arr[right];
//			 arr[right]=temp;
//			 left++;
//			 right--;
//		}
//		System.out.println(Arrays.toString(arr));	
		
		
		// reverse string//
		
//		char [] s="hello".toCharArray();
//		int left=0;
//		int right=s.length-1;
//		while(left<right) {
//			char temp=s[left];
//			 s[left++]=s[right];
//			 s[right--]=temp;
//		}
//		
//		System.out.println(new String(s));	
		
		
		
		
		  
		
		// string palindrome
		
//		String s="Hello";
//		String original=s;
//		int left=0;
//		int right=s.length()-1;
//		boolean ispalindrome=true;
//		
//		
//		while(left<right) {
//			if(s.charAt(left)!=s.charAt(right)) {
//				ispalindrome=false;
//				break;
//			}
//			left++;
//			right--;
//		}
//			if(ispalindrome) {
//				System.out.println("yes");
//			}
//			else {
//				System.out.println("no");
//			}

		
		
		
		//remove duplicate in array
		
//		int arr1[]= {2,2,5,6};
//		int j=0;
//		for(int i=1;i<arr1.length;i++) {
//			if(arr1[i]!=arr1[j]) {
//				arr1[j+1]=arr1[i];
//				j++;
//				}
//		}
//		System.out.println(Arrays.toString(Arrays.copyOf(arr1,j+1)));
		
		
		
		// move zeros to end//
		
//		int  arr2[]= {0,1,0,3,1,2};
//		int j=0;
//		for(int i=0;i<arr2.length;i++) {
//			if(arr2[i]!=0) {
//				int temp=arr2[i];
//				arr2[i]=arr2[j];
//				arr2[j]=temp;
//				j++;
//			}
//		}
//		System.out.println(Arrays.toString(arr2));
		
}
}
