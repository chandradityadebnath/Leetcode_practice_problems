class Solution {
    public String longestCommonPrefix(String[] strs) {
        // sorting the array
        Arrays.sort(strs);
        String str1=strs[0];
        String str2=strs[strs.length-1];
        int index=0;
        while(index<str1.length() && index<str2.length())
        {
            if(str1.charAt(index)==str2.charAt(index)) //func of charAt is to extract the specific word at a given index
            {
                index++;
            }
            else
            {
                break;
            }
        }
        return index==0? "": str1.substring(0,index); //if index is not equal to zero it'll take the substring
           
        
        
    } 
    
}