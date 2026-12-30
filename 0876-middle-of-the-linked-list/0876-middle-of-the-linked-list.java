/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode temp = head;
        int count = 0;
        while(temp != null){
            count++;
            temp = temp.next;
        }
        int index;
        if (count % 2 == 0) {
            index = (count / 2) + 1;
        } else {
            index = (int) Math.ceil(count / 2.0);
        }

        temp = head;
        for(int i = 1; i <= index;i++){
            if(i == index){
                head = temp;
            }else{
                temp = temp.next;
            }
        }
        return head;
    }
}