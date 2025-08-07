
import java.util.Arrays;



public class Strings {
    public static void main(String[] args) {
        String name="Rakshith kumar";
        StringBuilder sb=new StringBuilder();

        System.out.println(name.toLowerCase());
        for(int i=0;i<26;i++){
            char ch=(char)('a'+i);
            sb.append(ch);
        }
        System.out.println(sb.toString());
        System.out.println(sb.reverse().toString());
        System.out.println(Arrays.toString(name.split(" ")));
        System.out.println(name.charAt(2));
        System.out.println("Rakshith".strip());
        
    }
}
