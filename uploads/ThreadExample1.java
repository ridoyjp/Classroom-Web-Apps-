public class ThreadExample1 {
    public static void main(String[] args) {
        Thread thread = Thread.currentThread();
        String name = thread.getName();

        System.out.println("mainメソッドを実行しているスレッド=" + name);

        AThread a = new AThread();  // スレッドは初期状態
        BThread b = new BThread();  // スレッドは初期状態

        a.start();  // スレッドを実行可能状態にする
        b.start();  // スレッドを実行可能状態にする
    }
}

class AThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            // run()を実行しているスレッドオブジェクトを取得する
            Thread thread = Thread.currentThread();
            String name = thread.getName();
            System.out.println("スレッドの名前=" + name);
            try {
                Thread.sleep(200);  // 0.2秒間の休止
            } catch (InterruptedException e) {
            }
        }
    }
}

class BThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            // run()を実行しているスレッドオブジェクトを取得する
            Thread thread = Thread.currentThread();
            String name = thread.getName();
            System.out.println("スレッドの名前=" + name);
            try {
                Thread.sleep(200);  
            } catch (InterruptedException e) {
            }
        }
    }
}