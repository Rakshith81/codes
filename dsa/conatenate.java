public class conatenate {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};
        int[] result = concate(nums);
        for (int num : result) {
            System.out.print(num + " ");
        }
        System.out.println();
        
    }
    static int[] concate(int[] nums){
        int n=nums.length;
        int[] ans=new int[n*2];
        System.arraycopy(nums, 0, ans, 0, n);
        System.arraycopy(nums, 0, ans, n, n);
        return ans;


    }
    
}
