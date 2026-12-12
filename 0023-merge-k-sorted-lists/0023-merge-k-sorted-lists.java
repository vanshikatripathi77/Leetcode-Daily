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
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(ListNode lis:lists){
            while(lis!=null){
                pq.add(lis.val);
                lis=lis.next;
            }
        }

        ListNode newnode=new ListNode();
        ListNode dummy=newnode;
        while(!pq.isEmpty()){
            ListNode ptr=new ListNode(pq.poll());
            dummy.next=ptr;
            dummy=dummy.next;
        }
        return newnode.next;
    }
}