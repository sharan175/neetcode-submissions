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
       ListNode h2=head;
       ListNode h4=null;
       ListNode h5=head;
       while(h5!=null){
        h5=h5.next;
        h2.next=h4;
        h4=h2;
        h2=h5;
       }
       return h4;
    }
}
