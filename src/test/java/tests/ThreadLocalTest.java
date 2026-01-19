package tests;

public class ThreadLocalTest {

    public static void main(String[] args) {
        ThreadLocal threadLocal = new ThreadLocal();
        threadLocal.set("Amod");
        System.out.println(threadLocal.get());
        threadLocal.remove();
        System.out.println(threadLocal.get());

        ThreadLocal<Integer> threadLocal1 = new ThreadLocal<>();
     Runnable task=()->{
    //threadLocal1.set((int) (Math.random() * 100));
    System.out.println(Thread.currentThread().getName()+" value    "+Thread.currentThread().getId());
};

        Thread t1=new Thread(task,"Thread-1");
        Thread t2=new Thread(task,"Thread-2");
        Thread t3=new Thread(task,"Thread-3");
        Thread t4=new Thread(task,"Thread-4");
        Thread t5=new Thread(task,"Thread-5");
        Thread t6=new Thread(task,"Thread-6");
        Thread t7=new Thread(task,"Thread-7");
        t1.start();
        t2.start();
        t3.start();
        t4.start();    t5.start();    t6.start();    t7.start();   // t3.start();

    }
}
