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
    public ListNode reverseKGroup(ListNode head, int k) {
        
        ListNode tempHead = new ListNode(-1);
        tempHead.next = head;
        ListNode prevTail = tempHead;

        while(prevTail.next!=null){
            ListNode node = prevTail.next;
            ListNode kTail = getK(node, k);
            if(kTail!=null){
                ListNode next = kTail.next;
                kTail.next = null;

                ListNode arr[] = reverse(node);

                prevTail.next = arr[0];
                arr[1].next = next;

                prevTail = arr[1];
            }else{
                break;
            }
        }

        return tempHead.next;
        //return reverse(head)[1];
        
    }

    private ListNode[] reverse(ListNode head){
        ListNode tempHead = new ListNode(-1);
        ListNode tail = head;
        while(head!=null){

            ListNode temp = head.next;
            head.next = tempHead.next;
            tempHead.next = head;

            head = temp;
        }
        ListNode arr[] = {tempHead.next, tail};
        return arr;
    }


    private ListNode getK(ListNode head, int k){
        if(k==1) return head;
        int i = 1;
        ListNode node = head;
        while(node.next!=null && i<k){
            node = node.next; 
            i++;
        }
        if(i<k) return null;
        else return node;
    }
}


/*

getKTail(node)

    k==1 return head
    int i=1;
    while(node.next!=null && i<k){
        node = node.next i++
    }
    return i<k null else node

prevTail
    node = prevTail.next
    ktail = 
    reverse
    prevTail.next = ktail


*/
