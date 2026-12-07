package my.work.demo.string;

public class StringGeneration {

    static void main() {
        String s1 = "abc";
        String s2 = new String("abc");
        String s3 = new String(new char[]{'a', 'b', 'c'});
        String s4 = new String(new byte[]{97, 98, 99});

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
    }

}
