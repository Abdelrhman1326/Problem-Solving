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
    private static ListNode reverse(ListNode reversed, ListNode node) {
        if (node == null) return reversed;
        ListNode n = new ListNode(node.val, reversed);
        return reverse(n, node.next);
    }

    public ListNode reverseList(ListNode head) {
        return reverse(null, head);
    }
}