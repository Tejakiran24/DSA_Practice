n = int(input("Enter a natural number: "))

def recursion(n):
    if n == 0:          
        return 0
    else:               
        return n + recursion(n - 1)

result = recursion(n)
print("Sum of first", n, "natural numbers is:", result)
