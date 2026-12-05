if __name__ == '__main__':
    n = int(input())
    arr = list(map(int, input().split()))
    maxnum=arr[0]
    res=-1
    for num in arr:
        if maxnum<num:
            maxnum=num
        if res<num and num<maxnum:
            res=num
    print(res)
        
