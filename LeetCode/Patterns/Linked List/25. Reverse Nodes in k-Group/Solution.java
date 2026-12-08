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

    static ListNode reverseLL(ListNode temp) {
        ListNode front = null;
        ListNode prev = null;

        while(temp != null) {
            front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }

        return prev;
    }

    static ListNode getKthNode(ListNode temp , int k) {
        k -= 1;

        while(temp != null  &&  k > 0) {
            k--;
            temp = temp.next;
        }

        return temp;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ListNode nextNode = null;
        ListNode prevNode = null;
        ListNode kthNode = null;

        while(temp != null) {
            kthNode = null;
            kthNode = getKthNode(temp , k);

            if(kthNode == null) {
                if(prevNode != null)
                    prevNode.next = temp;
                
                break;
            }

            nextNode = kthNode.next;
            kthNode.next = null;
            reverseLL(temp);

            if(temp == head)
                head = kthNode;
            else
                prevNode.next = kthNode;

            prevNode = temp;
            temp = nextNode;
        }

        return head;
    }
}