/**
Class Fixed
**/
/**
 * Imported java.util.ArrayList;
 * Imported java.util.List;
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem3324;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    public List<String> stringSequence(String target) { // Focal Method
        List<String> result = new ArrayList<>();
        StringBuilder screen = new StringBuilder();
        
        for (char targetChar : target.toCharArray()) {
            screen.append('a');
            result.add(screen.toString());
            
            char currentChar = 'a';
            while (currentChar != targetChar) {
                currentChar = currentChar == 'z' ? 'a' : (char) (currentChar + 1);
                screen.setCharAt(screen.length() - 1, currentChar);
                result.add(screen.toString());
            }
        }
        return result;
    }
}