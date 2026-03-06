arr = [10, 5, 20, 8, 15]

n = len(arr)

if n < 3:
    print("Third largest element does not exist")
else:
    first = second = third = float('-inf')

    for num in arr:
        if num > first:
            third = second
            second = first
            first = num
        elif num > second and num != first:
            third = second
            second = num
        elif num > third and num != first and num != second:
            third = num

    if third == float('-inf'):
        print("Third largest element does not exist")
    else:
        print("Third largest element is:", third)
