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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode f=null;
        if(list1==null) return list2;
        if(list2==null) return list1;
        if(list1.val<list2.val){
            f=list1;
            list1=list1.next;
            f.next=null;
        }
        else{
            f=list2;
            list2=list2.next;
            f.next=null;
        }
        ListNode g=f;
        while(list1!=null && list2!=null){
            if(list1.val<list2.val){
            g.next=list1;
            list1=list1.next;
            g=g.next;
            g.next=null;
        }
        else{
            g.next=list2;
            list2=list2.next;
            g=g.next;
            g.next=null;
        }
        }
        if(list1!=null){
            g.next=list1;
        }
        if(list2!=null){
              g.next=list2;
        }
        return f;
    }
}