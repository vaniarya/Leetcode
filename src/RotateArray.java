import java.util.Arrays;


public class RotateArray {
    //Brute force
    public static void rotate(int[] nums, int k) {
        while(k>0){
            int temp =nums[0];
            for(int i=1; i<nums.length;i++){
                int c= nums[i];
                nums[i]=temp;
                temp = c;
            }
            nums[0]=temp;
            k--;
        }
    }
    //Optimized
    public static void rotateOp(int[] nums, int k){
        int[] copy = Arrays.copyOf(nums, nums.length);
        for(int i=0;i<nums.length;i++) {
            int pos = (i + k) % nums.length;
            nums[pos] = copy[i];
        }
    }

    public static void main(String[] args){
        int[] nums = {1,2,3,4,5,6,7};
        for(int i=0; i<nums.length;i++){
            System.out.print(nums[i]);
        }
        System.out.println("\n");
        int k = 3;
        rotateOp(nums, k);
        for(int i=0; i<nums.length;i++){
            System.out.print(nums[i]);
        }
    }
}

