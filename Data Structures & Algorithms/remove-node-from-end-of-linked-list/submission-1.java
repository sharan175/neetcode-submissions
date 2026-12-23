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
    public ListNode removeNthFromEnd(ListNode head, int n) {
      ListNode l1=head;
      int count=0;
      while(l1!=null){
        l1=l1.next;
        count++;
      }
      if(n==count){
        head=head.next;
        return head;
      }
      ListNode h=head;
      ListNode h1=head.next;
      count=count-n-1;
      while(count!=0){
        count--;
        h=h.next;
        h1=h1.next;
      }
      h.next=h1.next;
      return head;
    }
}
