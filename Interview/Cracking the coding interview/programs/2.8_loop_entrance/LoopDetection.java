/**
    Question: 2.8. Loop Detection: Given a circular linked list, implement an algorithm that returns the node at the beginning of the loop.
-  Implementation:
  - Floyd's Cycle-Finding Algorithm (Tortoise and Hare) assuming 1-based indexing: slow starts at 1 (head) and fast starts at 2 (head.next).
  - Phase 1: fast moves 2 steps, slow moves 1 step; starting fast at 2 (+1 head start) causes collision at (x - 1) inside the loop.
  - Phase 2: Reset slow = head (1) and advance fast = fast.next (to x); both are now k steps from the loop entrance and meet there at 1 step/tick.
- Complexity:
-  Time  : O(N) -> Phase 1: (k + x - 1) ticks + Phase 2: k ticks = 2k + x - 1 iterations (bounded by 2N)
-  Space : O(1) -> Only two pointer references (slow, fast)
 */
public class LoopDetection 
{
    static class Node 
    {
        int data;
        Node next;

        Node(int data) 
        {
            this.data = data;
            this.next = null;
        }
    }

    public static Node buildList(int totalNodes, int loopStartValue) 
    {
        Node head = new Node(1);
        Node current = head;
        Node loopEntrance = (loopStartValue == 1) ? head : null;

        for (int i = 2; i <= totalNodes; i++) 
        {
            current.next = new Node(i);
            current = current.next;
            if (i == loopStartValue) 
            {
                loopEntrance = current;
            }
        }

        current.next = loopEntrance;
        return head;
    }

    public static Node findLoopEntrance(Node head) 
    {
        // k = tail length (head -> entrance), L = loop length, x = collision offset inside loop (k + x = mL)
        // Assuming 1-based positions: slow starts at 1 (head), fast starts at 2 (head.next) -> +1 head start shifts collision 1 step early to (x - 1)
        if (head == null || head.next == null) 
        {
            return null;
        }
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) 
        {
            if (slow == fast) 
            {
                // Collided at (x - 1), which is (k + 1) steps before entrance; advance fast once to reach x (k steps away)
                slow = head;
                fast = fast.next;
                // Both slow (from 1 / head) and fast (from x) walk k steps at 1 step/tick to meet at loop entrance
                while (slow != fast) 
                {
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
            slow = slow.next;
            fast = fast.next.next;
        }
        return null;
    }

    public static void main(String[] args) 
    {
        int choice = 1;

        Node head = switch (choice) {
            case 1 -> buildList(10, 4); // 1 -> ... -> 10 -> 4 (k = 3, L = 7)
            case 2 -> buildList(11, 4); // 1 -> ... -> 11 -> 4 (k = 3, L = 8)
            case 3 -> buildList(21, 4); // 1 -> ... -> 21 -> 4 (k = 3, L = 18)
            case 4 -> buildList(6, 4);  // 1 -> ... -> 6 -> 4  (k = 3, L = 3)
            default -> throw new IllegalArgumentException("Invalid choice");
        };

        Node entrance = findLoopEntrance(head);
        System.out.println(entrance != null ? entrance.data : "No loop");
    }
}
