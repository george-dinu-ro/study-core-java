package my.work.demo.reflection;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class InvokeGetter {

    static void main() throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Constructor<Person> constructor = Person.class.getConstructor(String.class, int.class);
        Person person = constructor.newInstance("Dan", 22);

        Method getName = Person.class.getMethod("getName");
        String name = getName.invoke(person).toString();
        System.out.println("Name: " + name);

        Method getAge = Person.class.getMethod("getAge");
        int age = (int) getAge.invoke(person);
        System.out.println("Age: " + age);
    }

}
