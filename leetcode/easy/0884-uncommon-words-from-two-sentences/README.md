# Uncommon Words from Two Sentences

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A  **sentence**  is a string of single-space separated words where each word consists only of lowercase letters.

A word is  **uncommon**  if it appears exactly once in one of the sentences, and  **does not appear**  in the other sentence.

Given two  **sentences**  `s1` and `s2`, return  *a list of all the  **uncommon words***. You may return the answer in  **any order**.

 

Original
Java
 **Example 1:** 

 **Input:**  s1 = "this apple is sweet", s2 = "this apple is sour"

 **Output:**  ["sweet","sour"]

 **Explanation:** 

The word `"sweet"` appears only in `s1`, while the word `"sour"` appears only in `s2`.

 **Example 2:** 

 **Input:**  s1 = "apple apple", s2 = "banana"

 **Output:**  ["banana"]

 

 **Constraints:** 

- 1 <= s1.length, s2.length <= 200
- s1 and s2 consist of lowercase English letters and spaces.
- s1 and s2 do not have leading or trailing spaces.
- All the words in s1 and s2 are separated by a single space.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 100.00%)  
**Memory:** 42.6 MB (beats 93.22%)  
**Submitted:** 2026-12-06T06:15:07.999Z  

```java
class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String,Integer>m=new HashMap<>();
        for(String word: s1.trim().split(" ")){
            if(m.containsKey(word)){
                int v=m.get(word);
                m.put(word,(v+1));
            }else{
                m.put(word,1);
            }
        }
        for(String word: s2.trim().split(" ")){
            if(m.containsKey(word)){
                int v=m.get(word);
                m.put(word,(v+1));
            }else{
                m.put(word,1);
            }
        }
        List<String>r=new ArrayList<>();
        for(Map.Entry<String,Integer>me:m.entrySet()){
            String k=me.getKey();
            int v=me.getValue();
            if(v==1){
                r.add(k);
            }
        }
        String res[]=new String[r.size()];
        int k=-1;
        for(String word:r){
            res[++k]=word;
        }
        return res;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/uncommon-words-from-two-sentences/)