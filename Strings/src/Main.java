import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println(("Anjali").toUpperCase());
        // 'a' has ASCII value 97 and 'b' has ASCII value 98.
        //When two char values are added, Java promotes them to int.
        System.out.println('a'+'b');
        //When Strings are added using +, Java performs concatenation (joins them).
        System.out.println("a"+"b");//Double quotes represent Strings.
        //Character + integer -    'a' = 97 ,3 = integer ,Java promotes char to int.
        System.out.println('a'+3);
//Type casting to char-97+3=100,Then (char) converts the integer 100 back into its corresponding character.,Character with value 100 is d
        System.out.println((char)('a'+3));
        System.out.println("anjali" + new ArrayList<>()); //anjali[]
//String comparison
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));
    }
}
//String immutability
//String s = "Hello";
//s.concat(" World");
//
//System.out.println(s);