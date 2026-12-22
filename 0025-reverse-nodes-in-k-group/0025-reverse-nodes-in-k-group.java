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
        if(head==null ||k==1){
            return head;
        }
        ListNode dummy=new ListNode(0);
        dummy.next=head;
        ListNode groupPrev=dummy;
        while(true){
            ListNode kthNode=groupPrev;
            for(int i=0;i<k &&kthNode!=null;i++){
                kthNode=kthNode.next;
            }
            if(kthNode==null){
                break;
            }
            ListNode groupNext= kthNode.next;
            ListNode prev=groupNext;
            ListNode curr=groupPrev.next;
            while(curr!=groupNext){
                ListNode next=curr.next;
                curr.next=prev;
                prev=curr;
                curr=next;
            }
              ListNode temp = groupPrev.next;

            groupPrev.next = kthNode;
             groupPrev = temp;
        }
        return dummy.next;
         
    }
}