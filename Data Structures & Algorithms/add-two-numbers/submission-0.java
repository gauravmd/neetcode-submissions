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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {


        ListNode newHead = new ListNode(-1);

        ListNode node1 = l1;
        ListNode node2 = l2;
        int carry = 0;
        ListNode prev = newHead;
        while(node1!=null || node2!=null || carry!=0){
            ListNode node = new ListNode(carry);
            if(node1!=null){
                node.val += node1.val;
                node1 = node1.next;
            }

            if(node2!=null){
                node.val += node2.val;
                node2 = node2.next;
            }

            prev.next = node;
            prev = node;

            carry = node.val/10;
            node.val = node.val%10;

        }

        return newHead.next;
        
    }
}
