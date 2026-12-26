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
    public ListNode reverseList(ListNode head) {
        
        if(head==null) return null;

        ListNode node = head;
        ListNode reverse = new ListNode();
        ListNode temp = null;
        while(node!=null){
            temp = node.next;
            node.next = reverse.next;
            reverse.next = node;

            node = temp;
        }

        return reverse.next;


    }
}
