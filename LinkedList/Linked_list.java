package LinkedList;

class ListNode {
    int data;
    ListNode next;

    ListNode(int data) {
        this.data = data;
        this.next = null;
    }
}
public class Linked_list {
    public static ListNode findMiddle(ListNode head)

{
if(head==null)
    return null;
ListNode slow=head;
ListNode fast=head;

while (fast!=null && fast.next!=null)
{
    slow=slow.next;
    fast=fast.next.next;
}
return slow;
}
}
