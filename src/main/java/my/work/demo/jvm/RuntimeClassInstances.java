package my.work.demo.jvm;

public class RuntimeClassInstances {

    static void main() throws ClassNotFoundException {
        var person1 = new Person("John", 20);
        var clasz1 = person1.getClass();

        var person2 = new Person("Alice", 25);
        var clasz2 = person2.getClass();

        var clasz3 = Person.class;

        var clasz4 = Class.forName(Person.class.getName());

        System.out.println(clasz1);

        System.out.println(clasz2);

        System.out.println(clasz3);

        System.out.println(clasz4);

        System.out.println(clasz1 == clasz2);

        System.out.println(clasz1 == clasz3);

        System.out.println(clasz1 == clasz4);

        System.out.println(clasz1.getClassLoader());

    }

}
