
class Solution {
    public boolean hasCycle(ListNode head) {

     // Floyd's Cycle Detection Algorithm (Slow and Fast Pointer).

       ListNode fast = head;
       ListNode slow = head;

       while(fast != null && fast.next != null){

        slow = slow.next;
        fast = fast.next.next;

        if(slow == fast){
            return true;
        }
       }
       return false;
        
    }
}
