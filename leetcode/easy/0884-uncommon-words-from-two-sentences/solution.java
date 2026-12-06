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