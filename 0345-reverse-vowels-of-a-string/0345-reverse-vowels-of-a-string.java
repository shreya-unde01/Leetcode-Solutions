class Solution {
    public String reverseVowels(String s) 
    {
      char[] arr=s.toCharArray();
       int start = 0;
       int end = arr.length - 1;

       while(start<end)
       {
         while(start<end && !isVowel(arr[start]))
         {
            start++;
         }
         while(start<end && !isVowel(arr[end]))
         {
            end--;
         }

         char temp=arr[start];
         arr[start]=arr[end];
         arr[end]=temp;

         end--;
         start++;
       }
       return new String(arr);
    }

    public static boolean isVowel(char ch)
    {
        return "aeiouAEIOU".indexOf(ch)!=-1;
    }
}