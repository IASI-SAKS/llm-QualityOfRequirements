/**
Class Fixed
**/
/**
 * Imported java.util.Arrays;
 * Imported java.util.Deque;
 * Imported java.util.LinkedList;
**/
package it.cnr.iasi.saks.leetCodeDataset.mid.problem950;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class Solution {
    public int[] deckRevealedIncreasing(int[] deck) { // Focal Method
        Arrays.sort(deck);
        Deque<Integer> deque = new LinkedList<>();
        for (int i = deck.length - 1; i >= 0; --i) {
            if (!deque.isEmpty())
                deque.addFirst(deque.removeLast());
            deque.addFirst(deck[i]);
        }
        int[] result = new int[deck.length];
        int i = 0;
        for (int num : deque)
            result[i++] = num;
        return result;
    }
}
