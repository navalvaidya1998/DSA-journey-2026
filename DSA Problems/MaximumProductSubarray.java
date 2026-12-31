import java.util.*;
public class MaximumProductSubarray {

    /*
 * Day 46 - Maximum Product Subarray (LeetCode 152)
 *
 * Approach: Brute Force
 *
 * - Fix the starting index of each subarray.
 * - Initialize currentProd to 1 for every new starting index.
 * - Extend the subarray by iterating through the remaining elements.
 * - Multiply each element with currentProd to calculate the product.
 * - Update maxProd whenever a larger product is found.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 */
    public static void bruteforce(int arr[]){
        int maxProd = arr[0];
        for(int i=0;i<arr.length;i++){
            int currentProd = 1;
            for(int j=i;j<arr.length;j++){
                currentProd *= arr[j];
                maxProd=Math.max(maxProd,currentProd);
            }
        }
        System.out.println("Maximum subarray product is : "+maxProd);
    }

    /*
 * Day 46 - Maximum Product Subarray (LeetCode 152)
 *
 * Approach: Dynamic Programming (Optimal)
 *
 * - Maintain maxProduct to track the maximum product ending at the current index.
 * - Maintain minProduct to track the minimum product ending at the current index.
 * - If the current element is negative, swap maxProduct and minProduct
 *   because multiplying by a negative number reverses their roles.
 * - Calculate the new maximum and minimum products by either starting
 *   a new subarray or extending the previous product.
 * - Update result whenever a larger maximum product is found.
 * - Zero is handled automatically as it resets the running products.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
    public static void optimal(int arr[]){
        int maxProd = arr[0];
        int minProd = arr[0];
        int result = arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<0){
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }
            maxProd = Math.max(arr[i],maxProd*arr[i]);
            minProd = Math.min(arr[i],minProd*arr[i]);
            result = Math.max(maxProd,result);
        }
        System.out.println("Maximum subarray product is : "+result);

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
        bruteforce(arr);
        optimal(arr);
    }
}
