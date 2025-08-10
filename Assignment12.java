import java.util.LinkedList;
import java.util.Queue;
/*Day-12 Assignment Questions:
1. Write a Java program to demonstrate multi-threading by extending the Thread class.
--->Create a class MyThread that extends Thread.
--->Override the run() method to display the thread name and a message five times with a delay of 500 milliseconds
between prints.
--->In the main() method, create two objects of MyThread and start them.
--->Each thread prints its message independently, showing concurrent execution.
2. Write a Java program to create a thread using the Runnable interface.
--->Create a class TaskRunner that implements Runnable.
--->Inside the run() method, print the current thread name and a task-specific message 10 times with a delay of 1000ms.
--->In the main() method, create two Thread objects passing different TaskRunner instances and start both threads.
--->The console should reflect the concurrent execution of both tasks.
3. Write a Java program where one thread prints only even numbers and another prints only odd numbers from 1 to 20.
Synchronize the threads so that they print alternately (i.e., 1 2 3 4 ...).
4. Create a Java program with a shared counter. Spawn 3 threads, where each thread increments the counter 1000 times.
Use synchronization to avoid race conditions and display the final value.
5. Implement a basic producer-consumer problem using wait() and notify().
--->Producer thread should add items to a shared buffer.
--->Consumer thread should remove items.
Ensure the buffer size is limited to 5 items.. Use Threads to implement the ATM, where you create threads to check the
PIN, another thread to perform the cash withdrawal, another one to check the balance amount and print the receipt



1. Write a Java program to demonstrate multi-threading by extending the Thread class.
--->Create a class MyThread that extends Thread.
--->Override the run() method to display the thread name and a message five times with a delay of 500 milliseconds
between prints.
--->In the main() method, create two objects of MyThread and start them.
--->Each thread prints its message independently, showing concurrent execution.*/



// MyThreadDemo.java
class MyThread extends Thread {
    
    MyThread(String name) {
        super(name);
    }

    // Override run() method
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + " - laks " + i);
                Thread.sleep(500); 
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " was interrupted.");
        }
    }
}
class MyThreadDemo {
    public static void main(String[] args) {
        
        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");

        
        t1.start();
        t2.start();
    }
}
/*2. Write a Java program to create a thread using the Runnable interface.
--->Create a class TaskRunner that implements Runnable.
--->Inside the run() method, print the current thread name and a task-specific message 10 times with a delay of 1000ms.
--->In the main() method, create two Thread objects passing different TaskRunner instances and start both threads.
--->The console should reflect the concurrent execution of both tasks.*/


class TaskRunner implements Runnable {
    private String taskName;

    
    public TaskRunner(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                System.out.println(Thread.currentThread().getName() + " - " + taskName + " - Count " + i);
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " was interrupted.");
        }
    }
}
class Concurrent {
    public static void main(String[] args) {
        
        TaskRunner task1 = new TaskRunner("Downloading File");
        TaskRunner task2 = new TaskRunner("Processing Data");

        
        Thread t1 = new Thread(task1, "Thread-1");
        Thread t2 = new Thread(task2, "Thread-2");

        
        t1.start();
        t2.start();
    }
}
//3. Write a Java program where one thread prints only even numbers and another prints only odd numbers from 1 to 20.
//Synchronize the threads so that they print alternately (i.e., 1 2 3 4 ...).



class NumberPrinter {
           private int number = 1;
           private final int MAX = 20;

        public synchronized void printOdd() {
            while (number <= MAX) {
            
            while (number % 2 == 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            if (number <= MAX) {
                System.out.print(number + " ");
                number++;
                notify(); 
            }
        }
    }

    public synchronized void printEven() {
        while (number <= MAX) {
            
            while (number % 2 != 0) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            if (number <= MAX) {
                System.out.print(number + " ");
                number++;
                notify(); 
            }
        }
    }
}

class Numbers  {
    public static void main(String[] args) {
        NumberPrinter printer = new NumberPrinter();

        
        Thread oddThread = new Thread(() -> printer.printOdd());

        
        Thread evenThread = new Thread(() -> printer.printEven());

        oddThread.start();
        evenThread.start();
    }
}
/*4. Create a Java program with a shared counter. Spawn 3 threads, where each thread increments the counter 1000 times.
Use synchronization to avoid race conditions and display the final value.*/


class Counter {
    private int count = 0;

    
    public synchronized void increment() {
        count++;
    }

    public int getValue() {
        return count;
    }
}

class Counters {
    public static void main(String[] args) {
        Counter counter = new Counter();

        
        Runnable task = () -> {
            for (int i = 1; i <= 1000; i++) {
                counter.increment();
            }
        };

        
        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        Thread t3 = new Thread(task, "Thread-3");

      
        t1.start();
        t2.start();
        t3.start();

        
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        
        System.out.println("Final Counter Value: " + counter.getValue());
    }
}
/*5. Implement a basic producer-consumer problem using wait() and notify().
--->Producer thread should add items to a shared buffer.
--->Consumer thread should remove items.
Ensure the buffer size is limited to 5 items.. Use Threads to implement the ATM, where you create threads to check the
PIN, another thread to perform the cash withdrawal, another one to check the balance amount and print the receipt*/



class Buffer {
    private Queue<Integer> queue = new LinkedList<>();
    private final int LIMIT = 5;

    public synchronized void produce(int value) {
        while (queue.size() == LIMIT) { // Buffer full
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        queue.add(value);
        System.out.println("Produced: " + value);
        notify(); // Wake up consumer
    }

    public synchronized int consume() {
        while (queue.isEmpty()) { // Buffer empty
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        int value = queue.poll();
        System.out.println("Consumed: " + value);
        notify(); // Wake up producer
        return value;
    }
}

class Atm{
    public static void main(String[] args) {
        Buffer buffer = new Buffer();

        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                buffer.produce(i);
                try { Thread.sleep(500); } catch (InterruptedException e) {}
            }
        });

        Thread consumer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                buffer.consume();
                try { Thread.sleep(1000); } catch (InterruptedException e) {}
            }
        });

        producer.start();
        consumer.start();
    }
}
