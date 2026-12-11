package day2;

import java.util.Arrays;

public class Arrays_Inbuilt_Functions {

	public static void main(String[] args) {
		
		
		int [] nums= {10,20,30,40};
		int[] nums1= {1,-2,3,-4,5,-6,0,0};
		int [] arr= {2,4,3,7,5,9,8};
		int []a=new int[5];
		int[]a1= {10,20};
		int []b1= {10,30};
     	int [][] a2= {{1,2},{3,4}};
		int [][] b2= {{1,2},{3,4}};
		int sum=0;
		int largest=nums[0];
		int smallest=nums[0];
		
		
		//Arrays.sort(arr);
		
	    //Arrays.sort(arr,1,4);
				
		//int index=Arrays.binarySearch(arr, 9);   
		//System.out.println(Arrays.toString(arr));
				
		//Arrays.fill(a, 7);
				
		//Arrays.fill(a, 1,4,0);
				
//		Arrays.setAll(a, i->(i+1)*10);
//		System.out.println(Arrays.toString(a));
				
//		int []b=Arrays.copyOfRange(a,1,4);
//		System.out.println(Arrays.toString(a));
				
				

//		System.out.println(Arrays.compare(a1,b1));  //if array a greater then b output is positive ,if b is greater out put is negitive ,if both equal output is zero

//		System.out.println(Arrays.mismatch(a1, b1));//if both are equal output is zero else it will give  first miss matched index.
				

			
//		System.out.println(Arrays.deepToString(a2));
				
//		System.out.println(Arrays.deepEquals(a2,b2));
				
				
//		int sum1=Arrays.stream(nums).sum();
//		System.out.println(sum1);
				
				
//		int min=Arrays.stream(nums).min().orElse(0);
//		System.out.println(min);
				
//		int max=Arrays.stream(nums).max().orElse(0);
//		System.out.println(max);
				
				
//		double avg=Arrays.stream(nums).average().orElse(0);
//		System.out.println(avg);
				
				
	    long count=Arrays.stream(nums).filter(x->x%2!=0).count();
		System.out.println(count);
			

	}
}

