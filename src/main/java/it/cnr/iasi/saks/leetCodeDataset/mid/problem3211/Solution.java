/**
Class Fixed
**/
/**
 * This default constructor has been added later on. See comment below
 * The original Java solution on CodeLeet does not include the public method "validStrings", see comment below. 
 * Typo on "string" at line 47
 * Imported java.util.Arrays;
 * Imported java.util.List;
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem3211;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    private List<String> ans;

/** This default constructor has been added later on.
    The original Java solution on CodeLeet misses the constructor: https://leetcode.com/problems/generate-binary-strings-without-adjacent-zeros/solutions/5432107/pick-not-pick-with-condition-by-fahad06-x92g/
**/
    public Solution (){
        ans = new ArrayList();
    }
    
    private void f(int prev, StringBuilder str, int n) {
        if (str.length() == n) {
            ans.add(str.toString());
            return;
        }
        str.append('1');
        f(1, str, n);
        str.deleteCharAt(str.length() - 1);
        if (prev == 1) {
            str.append('0');
            f(0, str, n);
            str.deleteCharAt(str.length() - 1);
        } 
    }
    
/** The original Java solution on CodeLeet does not include this public method, only the private one: https://leetcode.com/problems/generate-binary-strings-without-adjacent-zeros/solutions/5432107/pick-not-pick-with-condition-by-fahad06-x92g/
    This way the Java implementation looks partial.
    This additional method has been developed by looking at the other implementations of the solution in C++ and Python3.
**/

    public List<String> validStrings(int n) { // Focal Method
        String a = "0", b = "1";
        ans.clear();
        f(0, new StringBuilder(a), n);
        f(1, new StringBuilder(b), n);
        return ans;
    }
}    
