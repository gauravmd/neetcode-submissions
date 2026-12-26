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

    ListNode head;

    public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null) return head;
        recurse(head);
        return this.head;
    }

    private void recurse(ListNode node){
        if(node.next==null){
            if(head==null){
                head = node;
            }
            return ;
        }else{
            ListNode tail = node.next;
            recurse(node.next);
            node.next = null;
            tail.next = node;
            return ;
        }
    }
}
