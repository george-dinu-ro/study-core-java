package my.work.demo.object.immutable;

public class ImmutableObjectV1 {

    private final int id;

    public ImmutableObjectV1(int id) {
        this.id = id;
    }

    public ImmutableObjectV1 setId(int id) {
        return (this.id == id) ? this : new ImmutableObjectV1(id);
    }

    static void main() {
        var ob1 = new ImmutableObjectV1(1);
        var ob2 = ob1.setId(1);
        var ob3 = ob1.setId(2);

        System.out.println(ob1 == ob2);
        System.out.println(ob1 == ob3);
    }

}
