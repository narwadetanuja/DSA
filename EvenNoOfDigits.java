public class EvenNoOfDigits{

       static int findNumbers(int[] nums){
        int count =0;
        for(int num: nums){
            int digits =0;
            int temp = num;

            while(temp>0){
                temp =temp/10;
                digits++;
            }
            if(digits %2==0){
                count++;
            }
        }
return count;
    } 

    public static void main(String[] args) {
        int[] nums = {12, 345, 2, 6, 7896};

        int result = findNumbers(nums);

        System.out.println(result);
    }
    }
    
    

