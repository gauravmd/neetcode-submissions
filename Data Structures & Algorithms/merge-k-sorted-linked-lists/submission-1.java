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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists==null || lists.length==0) return null;


        return mergeK(lists, lists.length-1);

    }

    private ListNode mergeK(ListNode[] lists, int end){
        if(end==0) return lists[0];

        int l = 0;
        int r = end;

        int mid = l+(r-l)/2;

        while(l<r){
            ListNode merged = merge(lists[l], lists[r]);
            lists[l] = merged;
            l++; r--;
        }

        return mergeK(lists, mid);
    }

    private ListNode merge(ListNode node1, ListNode node2){
        if(node1==node2) return node1;
        if(node1==null) return node2;
        if(node2==null) return node1;
        ListNode head = new ListNode(-1);
        ListNode node = head;
        while(node1!=null && node2!=null){
            if(node1.val<=node2.val){
                node.next = node1;
                node1 = node1.next;
            }else{
                node.next = node2;
                node2 = node2.next;
            }
            node = node.next;
        }
        if(node1!=null) node.next = node1;
        if(node2!=null) node.next = node2;

        return head.next;
    }
}
