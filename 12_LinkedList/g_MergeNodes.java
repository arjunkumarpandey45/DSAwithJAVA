
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class g_MergeNodes{

    public static ListNode mergeNodes(ListNode head) {

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        int sum = 0;
        head = head.next;

        while (head != null) {

            if (head.val == 0) {
                curr.next = new ListNode(sum);
                curr = curr.next;
                sum = 0;
            } else {
                sum += head.val;
            }

            head = head.next;
        }

        return dummy.next;
    }

    // Array to Linked List
    public static ListNode createList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        for (int num : arr) {
            curr.next = new ListNode(num);
            curr = curr.next;
        }

        return dummy.next;
    }

    // Print Linked List
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val);

            if (head.next != null) {
                System.out.print(" -> ");
            }

            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {0, 3, 1, 0, 4, 5, 2, 0};

        ListNode head = createList(arr);

        ListNode result = mergeNodes(head);

        System.out.print("Output: ");
        printList(result);
    }
}

