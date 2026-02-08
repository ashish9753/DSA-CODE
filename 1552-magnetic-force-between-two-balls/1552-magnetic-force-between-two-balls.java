class Solution {
    public boolean Posible(int[] arr, int m, int force){
        int count = 1;
        int lastPosition = arr[0];
        for(int i = 0; i<arr.length; i++){
            if(arr[i] - lastPosition >= force){
                count++;
                lastPosition = arr[i];
            }
        }
        return count >= m;
    }
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int lo = 1;
        int hi = position[position.length - 1] - position[0];
        int ans = 0;
        while(lo <= hi){
            int mid = lo + (hi - lo)/2;
            if(Posible(position, m, mid)){
                ans = mid;
                lo = mid+1;
            }
            else{
                hi = mid -1;
            }
        }
        return ans;
    }
}