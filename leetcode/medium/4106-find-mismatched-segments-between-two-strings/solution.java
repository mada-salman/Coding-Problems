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