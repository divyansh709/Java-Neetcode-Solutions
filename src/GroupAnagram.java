import java.util.*;

public class GroupAnagram {

    // O(m * nlogn)
    public List<List<String>> groupAnagrams1(String[] strs) {
        HashMap<String,List<String>> has = new HashMap<>();
        List<List<String>> l = new ArrayList<>();
        for(int i = 0 ; i<strs.length ; i++){
            String s = strs[i];
            char[] sortArray = s.toCharArray();
            Arrays.sort(sortArray);
            String sortedstring = new String(sortArray);
            if(!has.containsKey(sortedstring)){
                has.put(sortedstring,new ArrayList<String>());
            }
            has.get(sortedstring).add(s);
        }
        return new ArrayList<>(has.values());
    }

    // O (m * n)
    public List<List<String>> groupAnagrams2(String[] strs) {
        HashMap<String,List<String>> has = new HashMap<>();
        for(String s : strs){
            int arr[] = new int[26];
            for(char c : s.toCharArray()){
                arr[c-'a']++;
            }
            String dummy = Arrays.toString(arr);
            has.putIfAbsent(dummy, new ArrayList<>());
            has.get(dummy).add(s);
        }
        return new ArrayList<>(has.values());
    }
    public static void main(String[] args) {

    }
}
