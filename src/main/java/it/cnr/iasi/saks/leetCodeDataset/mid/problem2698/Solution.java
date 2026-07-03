package it.cnr.iasi.saks.leetCodeDataset.mid.problem2698;
public class Solution {
    public int punishmentNumber(int n) { // Focal Method
        //to store punishment number
        int punishmentNum = 0;

        //traverse the array
        for(int curr = 1;curr <= n ;curr++){

            //finding square
            int square = curr*curr;
            
            if(canPartition(square,curr))
              punishmentNum += square;
        }

        return punishmentNum;

    }
    private boolean canPartition(int num, int target){
        //invalid
        if(num < target || target < 0)
          return false;

        if(num == target)
          return true;

        return (canPartition(num/10,target-(num%10)) || canPartition(num/100,target-(num%100)) || canPartition(num/1000,target-(num%1000)));
    }
}
