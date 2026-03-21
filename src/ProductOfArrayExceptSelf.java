public class ProductOfArrayExceptSelf {
    public int[] productExceptSelf1(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        for(int i = 0 ; i<n ; i++){
            int k = 1;
            for(int j = 0 ; j<n ; j++){
                if(i!=j){
                    k = k * nums[j];
                }
            }
            res[i] = k;
        }
        return res;
    }

    public int[] productExceptSelf2(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int k = 1;
        int zeroispresent = 0;
        for(int i = 0 ; i <n ; i++){
            if(nums[i]!=0){
                k = k * nums[i];
            }
            else{
                zeroispresent++;
            }
        }
        for(int i = 0 ; i< n ; i++){
            if(nums[i]!=0 && zeroispresent == 0){
                res[i] = k/nums[i];
            }
            else if(nums[i] == 0 && zeroispresent == 1){
                res[i] = k;
            }
            else{
                res[i] = 0;
            }
        }
        return res;
    }

    public int[] productExceptSelf3(int[] nums) {
        int n = nums.length;
        int []res = new int[n];
        int []arr1 = new int[n];
        int []arr2 = new int[n];
        arr1[0] = 1;
        arr2[n-1] = 1;
        for(int i = 1 ; i <n ; i++){
            arr1[i] = arr1[i-1] * nums[i-1];
        }
        for(int j = n-2 ; j>=0 ; j--){
            arr2[j] = arr2[j+1] * nums[j+1];
        }
        for(int z = 0 ; z<n ; z++){
            res[z] = arr1[z] * arr2[z];
        }
        return res;
    }
    public static void main(String[] args) {

    }
}
