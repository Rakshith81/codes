class a{
    public void show(){
    System.out.println("this is a dynamic dispatch method example");
    }

}
class b extends a{
    public void show(){
        System.out.println("this is a dynamic dispatch method example");
    }

}
public class calc{
    public static void main(String[] args) {
    a obj=new a();
    obj.show();
    obj=new b();
    obj.show();
    }


}