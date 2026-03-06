def maxsum_subarr(arr,k):
    win_sum=sum(arr[:k])
    max_sum=win_sum
    for i in range(k,len(arr)):
        win_sum+=arr[i]
        win_sum-=arr[i-k]
        max_sum=max(max_sum,win_sum)
    return max_sum
arr=[2,1,5,1,3,2]
k=3
print("max sum sub array:",maxsum_subarr(arr,k))