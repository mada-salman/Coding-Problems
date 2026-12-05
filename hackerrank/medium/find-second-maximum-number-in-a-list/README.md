# Find the Runner-Up Score!

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the participants' score sheet for your University Sports Day, you are required to find the runner-up score. You are given $n$ scores. Store them in a list and find the score of the runner-up. 




**Input Format**

The first line contains $n$. The second line contains an array $A[$ $]$ of $n$ integers each separated by a space.  



**Constraints**

+ $2 \le n \le 10$  
+ $-100 \le A[i] \le 100$



**Output Format**

Print the runner-up score.

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T09:10:14.115Z  

```py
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
        

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/find-second-maximum-number-in-a-list/problem)