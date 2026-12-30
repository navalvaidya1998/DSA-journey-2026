import java.util.*;
public class RangeSumQueryImmutable {
/*
 * Day 45 - Range Sum Query - Immutable (LeetCode 303)
 *
 * Approach: Brute Force
 *
 * - Iterate through the array from left to right index.
 * - Initialize sum = 0 for every query.
 * - Add each element to sum until the right index is reached.
 * - Return the calculated range sum.
 *
 * Time Complexity: O(n) per query
 * Space Complexity: O(1)
 */
public static void bruteForce(int arr[],int left, int right){
    int sum=0;
    for(int i=left;i<=right;i++){
        sum+=arr[i];
    }
    System.out.println("Sum of index "+left+" to "+right+ " from bruteforce is : "+sum);
}  

/*
 * Day 45 - Range Sum Query - Immutable (LeetCode 303)
 *
 * Approach: Prefix Sum (Optimal)
 *
 * - Create a separate prefix sum array to preserve the original array.
 * - Store the first element directly in the prefix array.
 * - Calculate cumulative sums using the previous prefix sum and current element.
 * - For each query, subtract prefix[left - 1] from prefix[right].
 * - Handle left == 0 separately to avoid accessing a negative index.
 *
 * Time Complexity: O(n) preprocessing, O(1) per query
 * Space Complexity: O(n)
 */
public static void optimal(int arr[],int left,int right){
    int sum = 0; 
    if(left==0){
        sum = arr[right];
    }else{
        sum = arr[right]-arr[left-1];
    }
    System.out.println("Sum of index "+left+" to "+right+ " from optimal is : "+sum);
}
public static int[] createPrefix(int arr[]){
    int prefix[] = new int[arr.length];
    prefix[0]=arr[0];
    for(int i=1;i<arr.length;i++){
        prefix[i]=arr[i]+prefix[i-1];
    }
    return prefix;
}
public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of Array : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter Elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Entered Array : "+Arrays.toString(arr));
        System.out.println("Enter left index : ");
        int left = sc.nextInt();
        System.out.println("Enter right index : ");
        int right = sc.nextInt();
        bruteForce(arr,left,right);

        int prefix[] = createPrefix(arr);
        optimal(prefix,left,right);

    }
}
