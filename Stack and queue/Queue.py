class Queue:
    def __init__(self):
        self.queue = []

    def enqueue(self, data):
        self.queue.append(data)
        print(f"Enqueued {data}")

    def dequeue(self):
        if self.is_empty():
            print("Queue Underflow")
            return None
        return self.queue.pop(0)

    def peek(self):
        if self.is_empty():
            print("Queue is empty")
            return None
        return self.queue[0]

    def is_empty(self):
        return len(self.queue) == 0

    def size(self):
        return len(self.queue)
q=Queue()
q.enqueue(2)
q.enqueue(3)
q.enqueue(5)
print("Dequeued:", q.dequeue())
print("Front:", q.peek())
print("Size:", q.size())
print("Is Empty:", q.is_empty())