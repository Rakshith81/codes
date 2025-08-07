@FunctionalInterface
interface book{
    void paper(int size);

}
public class detail{
    public static void main(String args[]){
        book b =(size) ->{
            System.out.println("the size is"+size);

        };
        b.paper(20);
    }
}