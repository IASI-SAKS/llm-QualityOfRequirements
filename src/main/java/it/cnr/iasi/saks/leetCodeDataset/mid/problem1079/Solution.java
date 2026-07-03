package it.cnr.iasi.saks.leetCodeDataset.mid.problem1079;
public class Solution {
    public int numTilePossibilities(String tiles) { // Focal Method
        int[] count = new int[26];
        for (char c : tiles.toCharArray())
            count[c - 'A']++;
        return dfs(count);
    }

    private int dfs(int[] count) {
        int sum = 0;
        for (int i = 0; i < 26; ++i) {
            if (count[i] == 0) continue;
            count[i]--;
            sum += 1 + dfs(count);
            count[i]++;
        }
        return sum;
    }
}
