package Padhu.com;

public class Third_largest {
	public static void main(String[] args) {
		int[] arr= {10,20,30,40,12};
		int count=0;
		int max=-1;
		for(int i=0;i<arr.length;i++) {
			while(i<=arr.length) {
				
				if(arr[i]>max && count<2) {
					max=arr[i];
				count++;
					
				}
				break;
			}
		}
		System.out.println(max);
	}
}
