import java.util.Arrays;
import java.util.HashSet;

public class HasDuplicate {

    // Brute Force Approach
    // Time Complexity : O(N^2)
    // Space Complexity : O(1)
    public boolean hasDuplicate1(int[] nums) {
        int len  = nums.length;
        for(int i = 0 ; i <len-1 ; i++){
            for(int j = i+1 ; j<len ; j++){
                if(nums[i]==nums[j]){
                    return true;
                }
            }
        }
        return false;
    }

    // 2nd Method : Sorting
    // Time Complexity : O(NLogN) + O(N) = O(NLogN)
    // Space Complexity : O(1)
    public boolean hasDuplicate2(int[] nums) {
        Arrays.sort(nums);
        int len = nums.length;
        for(int i = 0 ; i<len-1 ; i++){
            if(nums[i]==nums[i+1]){
                return true;
            }
        }
        return false;
    }

    // 3rd Method : HashSet
    // Time Complexity : O(N)
    // Space Complexity : O(N)
    public boolean hasDuplicate3(int[] nums) {
        HashSet<Integer> hs = new HashSet<>();
        for(int i : nums){
            hs.add(i);
        }
        return hs.size()==nums.length ? false : true;
    }

    // Stream Api
    public boolean hasDuplicate4(int[] nums) {
        return Arrays.stream(nums).distinct().count() < nums.length;
    }

    public static void main(String[] args) {
        int nums[] = {1,2,2,3};
    }
}
