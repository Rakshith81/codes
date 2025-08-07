
import java.util.Scanner;

interface InnerTest {
    int marks=15;
    String name="test";
    void show();
    void display();



    
}
class overtest implements InnerTest{
    Scanner scan = new Scanner(System.in);
    int result;
    int a=new Scanner(System.in).nextInt(); ;
    int b=new Scanner(System.in).nextInt(); ;
    int x;
    public void show() {
        System.out.println("Marks: " + marks);
        System.out.println("Name: " + name);
    }
    public void display(){
        for(int i=0;i<=10;i++) {
            int result=a+(b*i);
            System.out.println(result);

        }
    }
}

public class Test {
    public static void main(String[] args) {
        overtest obj=new overtest();
        obj.show();
        InnerTest obj1 = new overtest();
        obj1.display();

        
        
       
    }
}