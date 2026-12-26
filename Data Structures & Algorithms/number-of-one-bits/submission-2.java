class Solution {
    public int hammingWeight(int n) {
        return solve(n);
    }
    int solve(int n){
        if(n==0) return 0;
        return 1+solve(n&(n-1));
    }
}
