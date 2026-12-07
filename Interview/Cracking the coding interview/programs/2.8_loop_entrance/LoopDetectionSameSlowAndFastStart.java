/**
    Question: 2.8. Loop Detection: Given a circular linked list, implement an algorithm that returns the node at the beginning of the loop.
-  Implementation:
  - Floyd's Cycle-Finding Algorithm (Tortoise and Hare) where both slow and fast start at head (1).
  - Phase 1: fast moves 2 steps, slow moves 1 step; they collide at offset x inside the loop (k + x = mL).
  - Phase 2: Reset slow = head (1) while fast stays at collision node x; both are k steps from the loop entrance and meet there at 1 step/tick.
- Complexity:
-  Time  : O(N) -> Phase 1: (k + x) ticks + Phase 2: k ticks = 2k + x iterations (bounded by 2N)
-  Space : O(1) -> Only two pointer references (slow, fast)
 */
public class LoopDetectionSameSlowAndFastStart 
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
        // Both slow and fast start at head (1) -> collide directly at offset x inside the loop
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) 
        {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) 
            {
                // Collided at x, which is (mL - x) = k steps before entrance; no +1 offset adjustment needed
                slow = head;
                // Both slow (from head) and fast (from x) walk k steps at 1 step/tick to meet at loop entrance
                while (slow != fast) 
                {
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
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
