from collections import deque

class Stack:
    def __init__(self):
        self.q1 = deque()
        self.q2 = deque()

    def push(self, x):
        self.q2.append(x)
        while self.q1:
            self.q2.append(self.q1.popleft())
        self.q1, self.q2 = self.q2, self.q1

    def pop(self):
        if not self.q1:
            return "Stack is empty"
        return self.q1.popleft()

    def top(self):
        if not self.q1:
            return "Stack is empty"
        return self.q1[0]

    def is_empty(self):
        return len(self.q1) == 0


s = Stack()
s.push(10)
s.push(20)
s.push(30)
print(s.pop())  
print(s.top())   
