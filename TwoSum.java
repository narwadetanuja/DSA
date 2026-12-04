// import java.util.Arrays;
import java.util.HashMap;

public class TwoSum{
    public int[] twosum(int[] nums, int target){
        HashMap < Integer , Integer > map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int Complement = target - nums[i];
            if(map.containsKey(Complement)){
                return new int[] {map.get(Complement),i};
            }else{
                map.put(nums[i],i);
            }
        }
throw new IllegalArgumentException("No match");
    }

    //---for vs code--
    /*  

    public static void main(String[] args) {

        TwoSum obj = new TwoSum();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = obj.twosum(nums, target);

        System.out.println(Arrays.toString(result));
    }
     */
}
