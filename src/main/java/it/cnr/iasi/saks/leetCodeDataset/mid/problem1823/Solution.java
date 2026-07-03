package it.cnr.iasi.saks.leetCodeDataset.mid.problem1823;
public class Solution {
    public int findTheWinner(int n, int k) { // Focal Method
        return findTheWinner0Based(n, k)+1;
    }
    
    private int findTheWinner0Based(int n, int k) {
        if(k == 1) return n-1;
        if(n == 1) return 0;
        if(k <= n) {
            return findTheWinnerForLargeN(n, k);
        } else {
            return findTheWinnerForSmallN(n, k);
        }
    }
    
    private int findTheWinnerForLargeN(int n, int k) {
        int np = n - (n/k);
        int result = (k*(((findTheWinner0Based(np, k) - n%k)+np) % np))/(k-1);
        return result;
    }
    
    private int findTheWinnerForSmallN(int n, int k) {
        int result = 0;
        for(int i=1; i<=n; i++) {
            result = (result + k) % i;
        }
        return result;
    }
}
