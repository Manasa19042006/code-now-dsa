class Solution {
    public int longestSubarray(int[] arr, int k) {
        int left = 0, sum = 0, max = 0;

        for(int right = 0; right < arr.length; right++){
            sum += arr[right];

            while(sum > k){
                sum -= arr[left++];
            }

            if(sum == k){
                max = Math.max(max, right - left + 1);
            }
        }

        return max;
    }
}
