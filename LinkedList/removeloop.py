class Node:
    def __init__(self, data):
        self.data = data
        self.next = None


def removeloop(head):
    nodeset = set()
    prev = None

    while head:
        if head in nodeset:
            prev.next = None
            return

        nodeset.add(head)
        prev = head
        head = head.next


def print_list(head):
    temp = head
    while temp:
        print(temp.data, end=" -> ")
        temp = temp.next
    print("None")


head = Node(1)
head.next = Node(2)
head.next.next = Node(3)
head.next.next.next = Node(4)
head.next.next.next.next = Node(5)

head.next.next.next.next.next = head.next.next

removeloop(head)

print_list(head)
