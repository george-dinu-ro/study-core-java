package my.work.demo.multithreading.group;

public class CThreadGroup {

    static void main() {
        var parentGroup = new ThreadGroup("parent");
        var childGroup = new ThreadGroup(parentGroup, "child");
        childGroup.setMaxPriority(4);
        var thread = new Thread(childGroup, "thread1");

        System.out.println(thread.getThreadGroup().getName());
        System.out.println(thread.getName());
        System.out.println(thread.getPriority());
    }

}
