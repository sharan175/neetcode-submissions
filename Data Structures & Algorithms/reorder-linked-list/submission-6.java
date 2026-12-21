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
       ListNode h1=head;
       ListNode h2=head;
       ListNode h3=head;
       while(h2!=null && h2.next!=null ){
        h2=h2.next.next;
        h1=h1.next;
       }
       h2=h1.next;
       h1.next=null;
       // reverse the second half 
       ListNode h4=null;
       ListNode h5=h2;
       while(h5!=null){
        h5=h5.next;
        h2.next=h4;
        h4=h2;
        h2=h5;
       }
       //
       while(h3!=null && h4!=null){
        ListNode h9=h3;
        h9=h9.next;
        h3.next=h4;
        h3=h9;
        ListNode h10=h4;
        h10=h10.next;
        h4.next=h3;
        h4=h10;
       }
    }
}
