import java.util.*;

class Solution {
    public long solution(int n, int[] times) {
        long answer = 0;
        
        Arrays.sort(times);
        
        int min = times[0];
        int max = times[1];
        
        
        long maxTime = (long) n * max;
        long minTime = 1;
        while (minTime < maxTime) {
            long mid = (maxTime + minTime) / 2;
            
            if (op(mid, times, n)) { // 전부 가능
                maxTime = mid;
            } else {
                minTime = mid + 1;
            }
            
            
        }
        return minTime;
    }
    
    public boolean op(long mid, int[] times, int n) {
        long count = 0;
        for (int t : times) {
            count += (mid / t);
        }
        if (count >= n) {
            return true;
        }
        
        return false;
    }
}