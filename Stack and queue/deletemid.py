def delete_mid(stack,middle,current):
    if not stack:
        return
    if current==middle:
        stack.pop()
        return
    top=stack.pop()
    delete_mid(stack,middle,current+1)
    stack.append(top)
stack=[4,7,9,3,6]
n=len(stack)
middle=n//2
print("Original Stack:", stack)
delete_mid(stack,  middle,0)
print("Stack after deleting middle element:", stack)
