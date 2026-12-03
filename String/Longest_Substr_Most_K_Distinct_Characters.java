import java.util.*;

class string{
    public static int Longest_Substr_Most_K_Distinct_Characters(String s, int k){
        if(s.length() == 0 || k==0){
            return 0;
        }
        if(s.length() == 1 && k == 1){
            return 1;
        }
        int i=0;int j=0;int maxSum=0;
        HashMap<Character, Integer> map = new HashMap<>();
        while(i<s.length()){
            // map.clear();
            // map.marge(s.charAt(i),1,Integer::sum);
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i),0)+1);
            while(map.size()>k){
                if(map.get(s.charAt(j)) == 1){
                    map.remove(s.charAt(j));
                }else{
                    // map.marge(s.charAt(j),-1, Integer::sum);
                    map.put(s.charAt(j), map.getOrDefault(s.charAt(j),0)-1);
                }
                j++;
            }
            
            maxSum = Math.max(maxSum, i-j+1);
            i++;
        }
        return maxSum;
    }


    public static void main(String [] args){
        String s = "aaabbbccc";
        int k = 2;
        System.out.println(Longest_Substr_Most_K_Distinct_Characters(s,k));
        // System.out.println("Working...");
    }
}