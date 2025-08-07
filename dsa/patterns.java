public class patterns {
    public static void main(String[] args) {
        
        pattern5(3);
        
    }
    static void pattern5(int n){
        int originaln=n;
        n=2*n;
        for(int i=0;i<=n;i++){
            
            for(int j=0;j<=n;j++){
                int indexs=Math.min(Math.min(i,j),Math.min(n-i,n-j))+1;

                System.out.print(indexs+" ");
            }
            System.out.println();

        }
    }
    static void pattern2(int n){
        for(int i=0;i<2*n;i++){
            int totalcolinrow=i>n?2*n-i:i;
            for(int j=0;j<totalcolinrow;j++){
                System.out.print("* ");
            }
            System.out.println();

        }
    }
    static void pattern3(int n){
        for(int i=0;i<2*n;i++){
            int totalcolinrow=i>n?2*n-i:i;
            int spaces=n-totalcolinrow;
            for(int s=0;s<spaces;s++){
                System.out.print(" ");
            }
            for(int j=0;j<totalcolinrow;j++){
                System.out.print("* ");
            }
            System.out.println();

        }
    }
    static void pattern1(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
       
    }
}
