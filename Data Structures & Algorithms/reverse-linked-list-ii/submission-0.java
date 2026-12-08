
class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {

        // Create dummy node
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // Move prev to the node before left
        ListNode prev = dummy;

        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        // Current node at left position
        ListNode curr = prev.next;

        // Reverse the sublist
        for (int i = 0; i < right - left; i++) {

            ListNode next = curr.next;

            curr.next = next.next;

            next.next = prev.next;

            prev.next = next;
        }

        return dummy.next;
    }
}
