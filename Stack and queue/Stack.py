class stack_list:
    def __init__(self):
        self.stack = []

    def push(self, data):
        self.stack.append(data)
        print(f"Pushed {data} into stack")

    def pop(self):
        if self.is_empty():
            print("Stack Underflow")
            return None
        return self.stack.pop()

    def peek(self):
        if self.is_empty():
            print("Stack is empty")
            return None
        return self.stack[-1]

    def size(self):
        return len(self.stack)

    def is_empty(self):
        return len(self.stack) == 0
s=stack_list()
s.push(10)
s.push(20)
s.push(30)

s.pop()
print("Top:",s.peek())
print("size:",s.size())
print("iszempty:",s.is_empty())