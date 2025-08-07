
class bag1 implements  Runnable {
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("pencil is essential ");
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){System.out.println("Thread interrupted: " + e.getMessage());}

        }
    }
}
public class dict{
    public static void main(String[]args){
        Runnable obj1 = ()->{
        for(int i=0;i<5;i++){
            System.out.println("pen is essential ");
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException e){System.out.println("Thread interrupted: " + e.getMessage());}

        }
        
    
        };
        Runnable obj2 =new bag1();
        Thread t1=new Thread(obj1);
        try {
            Thread.sleep(1000);    
        } catch (Exception e) {
        }
        Thread t2=new Thread(obj2);
        t1.start();
        t2.start();
        
    }
}