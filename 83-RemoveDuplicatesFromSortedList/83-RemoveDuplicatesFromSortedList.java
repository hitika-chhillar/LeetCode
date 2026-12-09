// Last updated: 12/9/2026, 4:30:21 PM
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
    public ListNode deleteDuplicates(ListNode head) {

       if(head == null){
        return head;
       }
       ListNode officer = head;
       int res = 1;
       ListNode cm = head.next;

       while(cm != null){

        if(officer.val == cm.val){
           cm = cm.next;
           officer.next = cm;
        }
        else{
            officer = cm;
            cm = cm.next;
            res++;
        }
       }
       return head;
    }
}