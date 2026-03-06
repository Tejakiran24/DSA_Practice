def minmaxrec(arr,index):
    if index==0:
        return [arr[0],arr[0]]
    res=minmaxrec(arr,index-1)
    if arr[index]<res[index]:
        res[0]=arr[index]
    if arr[index]>res[index]:
        res[1]=arr[index]
    return res
def minmaxrec(arr):
    return minmaxrec(arr, len(arr) - 1)

if __name__ == '__main__':
    arr = [1, 4, 3, -5, -4, 8, 6]
    
    res1 = minmaxrec(arr)
    
    print(res1[0], res1[1])
    

    
    