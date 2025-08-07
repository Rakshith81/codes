
public class evenss {
    public static void main(String[] args) {
        int[] arr={22,345,-3456,765};
        System.out.println(evennumbers(arr));
    }
    static int evennumbers(int[] arr){
        int count=0;
        for(int num : arr){
            if(even(num)){
                count++;

            }
            
        }
        return count;
    }
    static boolean even(int nums){
        int noofdigits=digits(nums);
        return noofdigits%2==0;
    }
    static int digits(int n){
        if(n<0){
            n=n*-1;
        }

        int count=0;
        while(n>0){
            count++;
            n/=10;


        }
        return count;
    }    
    

    
}
