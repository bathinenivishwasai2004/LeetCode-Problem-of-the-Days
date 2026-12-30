/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        HashMap<ListNode,Integer> map = new HashMap<>();
        int index = 0;
        ListNode currNode = head;
        while(currNode != null){
            if(map.containsKey(currNode)){
                return currNode;
            }
            map.put(currNode,index);
            index++;
            currNode = currNode.next;
        }
        return null;
    }
}