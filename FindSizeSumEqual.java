import java.util.*;

public class FindSizeSumEqual {
       public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		System.out.print("Enter the Array1 Size:");
		int n1=in.nextInt();
		int arr1[]=new int[n1];
		int sum1=0;
		for(int i=0;i<n1;i++){
		    arr1[i]=in.nextInt();
		    sum1+=arr1[i];
		}
		System.out.print("Enter the Array2 Size:");
		int n2=in.nextInt();
		int arr2[]=new int[n2];
		int sum2=0;
		for(int i=0;i<n2;i++){
		    arr2[i]=in.nextInt();
		    sum2+=arr2[i];
		}
		if(n1==n2){
		    if(sum1==sum2){
		        System.out.print("Same");
		    }
		}
		else{
		    System.out.print("Not same");
		}
	}
    
}
