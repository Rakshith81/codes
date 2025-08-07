import java.util.Map;

public class splits {
    public boolean canbeSplit(int[] nums) {
        Map<Integer, Integer>freqMap= new java.util.HashMap<>();
        for(int num:nums){
            freqMap.put(num,freqMap.getOrDefault(num,0)+1);

        }
        return canbeSplit(freqMap, nums.length / 2);
        
        
        
        
       
    }
}
