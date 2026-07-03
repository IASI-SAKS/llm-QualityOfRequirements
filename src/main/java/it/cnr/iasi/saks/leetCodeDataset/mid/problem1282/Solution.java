/**
Class Fixed
**/
/**
 * Declared TreeNode in a separate file, original solution got it commented
 * Imported java.util.ArrayList;
 * Imported java.util.HashMap;
 * Imported java.util.List;
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem1282;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) { // Focal Method
        HashMap<Integer, List<Integer>> temp_group = new HashMap<>();
        List<List<Integer>> result = new ArrayList<>();
        
        for(int i = 0; i < groupSizes.length; i++) {
            int size = groupSizes[i];
            temp_group.putIfAbsent(size, new ArrayList<>());
            temp_group.get(size).add(i);
            
            if(temp_group.get(size).size() == size) {
                result.add(new ArrayList<>(temp_group.get(size)));
                temp_group.get(size).clear();
            }
        }
        return result;
    }
}
