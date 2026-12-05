
public class Solution {
    public ListNode detectCycle(ListNode head) {

        // Step 1: Initialize slow and fast pointers
        ListNode slow = head;
        ListNode fast = head;

        // Step 2: Find the meeting point
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            // Cycle exists if both pointers meet
            if (slow == fast) {

                // Step 3: Move slow pointer back to head
                slow = head;

                // Step 4: Move both pointers one step at a time
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }

                // Their meeting point is the cycle's starting node
                return slow;
            }
        }

        // No cycle exists
        return null;
    }
}
