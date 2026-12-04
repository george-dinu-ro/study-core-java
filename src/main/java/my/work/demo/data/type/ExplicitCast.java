package my.work.demo.data.type;

public class ExplicitCast {

    static void main() {
        int i = 100;
        byte b = (byte) i;
        System.out.println(b);

        int a = 97;
        char ch = (char) a;
        System.out.println(ch);

        int d = 130;
        byte e = (byte) d;
        System.out.println(e);
    }

}
