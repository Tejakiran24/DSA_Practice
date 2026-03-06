class Stack:
    def __init__(self):
        self.stack = []

    def push(self, x):
        self.stack.append(x)

    def pop(self):
        return self.stack.pop()

    def is_empty(self):
        return len(self.stack) == 0


def is_valid_parenthesis(s):
    st = Stack()
    pairs = {')': '(', '}': '{', ']': '['}

    for ch in s:
        if ch in '({[':
            st.push(ch)
        elif ch in ')}]':
            if st.is_empty():
                return False
            if st.pop() != pairs[ch]:
                return False

    return st.is_empty()
s = "{[()]}"
print(is_valid_parenthesis(s))
