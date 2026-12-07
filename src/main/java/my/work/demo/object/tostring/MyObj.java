package my.work.demo.object.tostring;

public class MyObj {

    static void main() {
        var obj = new MyObj();

        System.out.println("toString: " + obj);
        System.out.println("hashcode: " + obj.hashCode());
        System.out.println("hashcode -> hex: " + Integer.toHexString(obj.hashCode()));
        System.out.println("hex -> hashcode: " + Integer.parseUnsignedInt(obj.toString().split("@")[1], 16));
    }

}
