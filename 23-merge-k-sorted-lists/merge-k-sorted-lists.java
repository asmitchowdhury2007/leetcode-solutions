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
    class Node{
        int value;
        int row_no;
        int node_number;
        Node(int val,int row_no,int node_number){
            this.value = val;
            this.row_no = row_no;
            this.node_number = node_number;
        }
    }
    public int NodeNumber(ListNode[] lists , int row_no){
        ListNode head = lists[row_no];
        int count = 0;
        if(head == null){
            return 0;
        }
        while(head!=null){
            count++;
            head = head.next;
        }
        return count;
    }
    public int getValue(ListNode[] lists , int row_no, int nodeNumber){
        ListNode head = lists[row_no];
        while(nodeNumber>1){
            head = head.next;
            nodeNumber--;
        }
        return head.val;
    }
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode result = new ListNode();
        ListNode current = result ;
        PriorityQueue<Node> pq = new PriorityQueue<>((a,b)->{
            return a.value-b.value;
        });
        int rows = lists.length;
        for(int i=0;i<rows;i++){
            if(lists[i]!=null){
                Node newNode = new Node(lists[i].val,i,1);
                pq.add(newNode);
            }
        }
        while(!pq.isEmpty()){
            Node top = pq.peek();
            current.next = new ListNode(top.value);
            current = current.next;
            pq.poll();
            int current_node_number = top.node_number;
            if(++current_node_number <= NodeNumber(lists,top.row_no) ){
                Node newNode = new Node(getValue(lists,top.row_no,current_node_number),top.row_no,current_node_number);
                pq.add(newNode);
            }
        }
        return result.next;
    }
}