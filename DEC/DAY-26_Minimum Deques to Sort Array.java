// Minimum Deques to Sort Array

 import java.util.*;

  class Solution {
      public int minDeques(int[] arr) {

          int n = arr.length;

          // Step 1: Coordinate compression
          int[] sorted = arr.clone();
          Arrays.sort(sorted);

          // Step 2: Track previously processed ranks
          TreeSet<Integer> seen = new TreeSet<>();

          List<int[]> intervals = new ArrayList<>();

          for (int num : arr) {

              int x = Arrays.binarySearch(sorted, num);

              Integer lower = seen.lower(x);
              Integer higher = seen.higher(x);

              // Both a smaller and a larger element
              // already exist
              if (lower != null && higher != null) {

                  intervals.add(new int[]{
                      lower, higher - 1
                  });
              }

              seen.add(x);
          }

          // Step 3: Sort intervals by ending position
          intervals.sort((a, b) ->
              Integer.compare(a[1], b[1])
          );

          // Step 4: Greedy interval covering
          int cuts = 0;
          int lastCut = -1;

          for (int[] interval : intervals) {

              int left = interval[0];
              int right = interval[1];

              if (lastCut < left) {
                  lastCut = right;
                  cuts++;
              }
          }

          return cuts + 1;
      }
  }
