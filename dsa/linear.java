public class linear {
    public static void main(String[] args) {
        String name ="Rakshith";
        char target='a';
        System.out.println(search(name,target));

        // int[] nums={1,4,5,8,21,23};
        // int target=21;
        // int res=linearsearch(nums, target);
        // System.out.println(res);
        
        
    }
    static boolean search(String str, char target){
        if(str.length()==0)
            return false;
        for(int i=0;i<str.length();i++){
            if(target == str.charAt(i))
                System.out.println(i);
        }  
        
    }
    
    // static int linearsearch(int[] arr,int target){
    //     if(arr.length==0)
    //         return -1;
    //     for(int index=0;index<arr.length;index++){
    //         int element=arr[index];
    //         if(element==target)
    //             return index;
    //     }
    //     return -1;    

}
