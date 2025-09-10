package Main;

class D extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("\tfrom ThreadD:i=" + 1);
        }
        System.out.println("Exit from D");
    }
}

class E extends Thread {
    public void run() {
        for (int j = 1; j <= 6; j++) {
            System.out.println("\tfrom ThreadE:j=" + 1);
        }
        System.out.println("Exit from E");
    }
}

class F extends Thread {
    public void run() {
        for (int k = 1; k <= 5; k++) {
            System.out.println("\tfrom ThreadF:" + 4);
        }
        System.out.println("Exit from F");
    }
}

public class prior2 {
    public static void main(String[] args) {
        D ThreadD = new D();
        E ThreadE = new E();
        F ThreadF = new F();

        ThreadF.setPriority(Thread.MAX_PRIORITY);
        ThreadE.setPriority(ThreadE.getPriority() + 1);
        ThreadD.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Start Thread D");
        ThreadD.start();
        System.out.println("Start Thread E");
        ThreadE.start();
        System.out.println("Start Thread F");
        ThreadF.start();
        System.out.println("End of main thread");
    }
}
