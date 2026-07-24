class Solution {
    public int fib(int n) {
        if(n<=1){
            return n;
        }
        int curr=1;
        int prev=0;
        for(int i=2;i<=n;i++){
            int next=curr+prev;
            prev=curr;
            curr=next;
            
        }
        return curr;
        
    }
}