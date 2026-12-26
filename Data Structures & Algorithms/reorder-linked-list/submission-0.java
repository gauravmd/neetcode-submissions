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
    public void reorderList(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
        }

        ListNode head2 = slow.next;
        slow.next = null;

        head2 = reverse(head2);

        ListNode head1 = head;
        while(head1!=null && head2!=null){
            ListNode next2 = head2.next;
            head2.next = head1.next;
            head1.next = head2;
            head1 = head1.next.next;
            head2 = next2;
        }

        //return head;
        
    }



    private ListNode reverse(ListNode head){
        ListNode tempHead = new ListNode(-1);
        ListNode node = head;
        while(node!=null){
            ListNode next = node.next;
            node.next = tempHead.next;
            tempHead.next = node;
            node = next;
        }
        return tempHead.next;
    }
}

/*


while (node!=null & node.next!=null)
    fast = fast.next.next;
    slow = slow.next

head2 = slow.next

reverse(head2) ;
temp = newListNode;
while(head2!=null){
    next = head2.next;
    head2.next = temp.next;
    temp.next = head2;
    head2 = next;
}
return temp.next;




*/
