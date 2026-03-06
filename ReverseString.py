def reverse_string(s):
    # Base case
    if len(s) == 0:
        return s
    
    return reverse_string(s[1:]) + s[0]
string = "lanaton"
reversed_string = reverse_string(string)

print("Original String:", string)
print("Reversed String:", reversed_string)
