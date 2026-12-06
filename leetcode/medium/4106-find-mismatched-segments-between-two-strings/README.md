# Find Mismatched Segments Between Two Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two strings `s1` and `s2` of the same length.

A  **mismatched segment**  is a  **maximal contiguous**  range of indices where the characters of `s1` and `s2` differ at every index.

Return a 2D array containing `[sub1, sub2]` for each mismatched segment, where `sub1` and `sub2` are the corresponding  **substrings**  from `s1` and `s2`, respectively. Return the segments in  **increasing**  order of their starting indices. If there are no mismatched segments, return an empty array.

 

Original
Java
 **Example 1:** 

 **Input:**  s1 = "earth", s2 = "empty"

 **Output:**  [["ar","mp"],["h","y"]]

 **Explanation:** 

- The characters at indices 1 and 2 differ, forming the mismatched segment ["ar","mp"].
- The characters at index 4 differ, forming the mismatched segment ["h","y"].

 **Example 2:** 

 **Input:**  s1 = "action", s2 = "nation"

 **Output:**  [["ac","na"]]

 **Explanation:** 

The characters at indices 0 and 1 differ, forming the mismatched segment `["ac","na"]`. All remaining characters are equal in both strings.

 **Example 3:** 

 **Input:**  s1 = "hot", s2 = "hot"

 **Output:**  []

 **Explanation:** 

The two strings are identical, so there are no mismatched segments.

 

 **Constraints:** 

- 1 <= s1.length == s2.length <= 100
- s1 and s2 consist of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 44.31%)  
**Memory:** 45.9 MB (beats 96.44%)  
**Submitted:** 2026-12-06T05:56:37.543Z  

```java
class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> res=new ArrayList<>();
        int n=s1.length();
        int i=0;
        int j=0;
        while(i<n){
            char c1=s1.charAt(i);
            char c2=s2.charAt(i);
            if(c1!=c2){
                StringBuilder str1=new StringBuilder();
                StringBuilder str2=new StringBuilder();
                str1.append(c1);
                str2.append(c2);
                j=i+1;
                while(j<n){
                    char ch1=s1.charAt(j);
                    char ch2=s2.charAt(j);
                    if(ch1==ch2){
                        break;
                    }
                    str1.append(ch1);
                    str2.append(ch2);
                    j++;
                }
                List<String>l=new ArrayList<>();
                l.add(str1.toString());
                l.add(str2.toString());
                res.add(l);
                i=j;
            }else{
                i++;
            }
        }
        return res;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-mismatched-segments-between-two-strings/)