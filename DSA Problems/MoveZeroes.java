import java.util.*;
public class MoveZeroes{
    /*
 * Day 44 - Move Zeroes (LeetCode 283)
 *
 * Approach: Two Pointers
 * - Use i to traverse the array.
 * - Use j to track the next position for a non-zero element.
 * - Swap non-zero elements to the front while maintaining their relative order.
 * - Move all zeroes to the end in-place.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
    public static void optimal(int arr[]){
        int position = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                if(i!=position){
                    int temp = arr[i];
                    arr[i] = arr[position];
                    arr[position] = temp;
                }
                position++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array Size : ");
        int n=sc.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Input Array : "+Arrays.toString(arr));
        optimal(arr);

    }
}