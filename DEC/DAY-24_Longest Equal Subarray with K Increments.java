/*
 Longest Equal Subarray with K Increments
Solved
Difficulty: MediumAccuracy: 64.66%Submissions: 891+Points: 4
Given an array arr[] of positive integers and an integer k, find the maximum length of a contiguous subarray whose elements can be made equal using at most k increments.

In one operation, you can increment any element of the array by 1.
An element can be incremented multiple times, but the total number of operations must not exceed k.
Note: You can only increase the elements, not decrease them.

Examples:

Input: arr[] = [2, 4, 8, 5, 9, 6], k = 6
Output: 3
Explanation: The subarray [8, 5, 9] can be converted into [9, 9, 9] using 5 increments. Hence, the maximum possible length is 3.
Input: arr[] = [2, 2, 4], k = 10
Output: 3
Explanation: The entire array can be converted into [4, 4, 4] using 4 increments.
Input: arr[] = [1, 2, 3, 4], k = 2
Output: 2
Explanation: The subarray [1, 2] can be converted into [2, 2] using 1 increment. No subarray of length 3 can be made equal within 2 increments.
Constraints:

1 ≤ arr.size() ≤ 105
1 ≤ arr[i] ≤ 109
0 ≤ k ≤ 109
*/

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
  public int longestEqualK(int[] arr, int k) {
    // code here
    int left = 0, maxLength = 0;
    long sum = 0;

    Deque<Integer> dq = new ArrayDeque<>();

    for (int right = 0; right < arr.length; right++) {
      sum += arr[right];

      while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[right])
        dq.pollLast();

      dq.offerLast(right);

      while ((long)arr[dq.peekFirst()] * (right - left + 1) - sum > k) {
        sum -= arr[left];
        if (dq.peekFirst() == left)
          dq.pollFirst();

        left++;
      }
      maxLength
                    = Math.max(maxLength, right - left + 1);
    }
      return maxLength;
    
  }
}
