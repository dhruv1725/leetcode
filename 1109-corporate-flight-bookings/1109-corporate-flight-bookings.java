class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
      int[] diff = new int[n];
      for(int[] flight:bookings){
        int first = flight[0];
        int last  = flight[1];
        int seats = flight[2];

        diff[first - 1] += seats;
        if(last<n){
            diff[last] -= seats;
        } 
      }
      int[] ans = new int[n];
      ans[0]=diff[0];
      for(int i=1; i<n; i++){
        ans[i] = ans[i-1] + diff[i];
      }   
      return ans;
    }
}