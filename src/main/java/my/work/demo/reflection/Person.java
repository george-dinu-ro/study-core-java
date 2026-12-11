package my.work.demo.reflection;

@MyAnnotation(name = "me", age = 10)
public class Person {

    private String name;

    private int age;

    Person() {
        System.out.println("Default constructor");
    }

    public Person(String name, int age) {
        System.out.println("Parametrized constructor");
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

}
