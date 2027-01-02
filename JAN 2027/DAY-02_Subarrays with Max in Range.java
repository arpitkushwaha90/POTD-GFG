/*
Subarrays with Max in Range
Solved
Difficulty: MediumAccuracy: 52.5%Submissions: 39K+Points: 4
Given an integer array arr[] and two integers l and r, find the number of subarrays whose maximum element lies in the range [l, r] (inclusive).

Examples:

Input: arr[] = [1, 2, 3, 4, 5], l = 2, r = 5
Output: 14
Explanation: Valid subarrays are: [2], [3], [4], [5], [1, 2], [2, 3], [3, 4], [4, 5], [1, 2, 3], [2, 3, 4], [3, 4, 5], [1, 2, 3, 4], [2, 3, 4, 5], [1, 2, 3, 4, 5].
Input: arr[] = [3, 1, 6, 4], l = 3, r = 6
Output: 9
Explanation: Valid subarrays are: [3], [6], [4], [3, 1], [1, 6], [6, 4], [3, 1, 6], [1, 6, 4], [3, 1, 6, 4].
Input: arr[] = [1, 2, 3, 4], l = 5, r = 7
Output: 0
Explanation: There is no subarray where the maximum is at least 5 and at most 7.
Constraints:

1 ≤ arr.size() ≤ 5 * 104
1 ≤ arr[i] ≤ 108
1 ≤ l ≤ r
r ≤ 108

*/

class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        // code here
        return countAtMost(arr,r) - countAtMost(arr,l-1);
    }
    
    private int countAtMost(int[] arr, int bound){
        int run = 0 ;
        int count = 0;
        
        for(int num : arr){
            if(num<=bound){
                run++;
                count += run;
            }else{
                run = 0;
            }
        }
        
        return count;
    }
}

/*
class Solution {
  public int countSubarrays(int[] arr, int l, int r) {
    // code here
    int lastAbove = -1, lastInRange = -1, count = 0;

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] > r)
        lastAbove = i;
      else if (arr[i] >= l)
        lastInRange = i;
      count += Math.max(0, lastInRange - lastAbove);
    }

    return count;
  }
}
*/
