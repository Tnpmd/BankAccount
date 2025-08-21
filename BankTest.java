import java.util.ArrayList;

public class BankTest {
public static void main(String[] args){
    // สร้าง Bank Account
    final BankAccount bankAccount = new BankAccount();

    // กำหนดค่าพารามิเตอร์
        final int numDThreads = 3;
        final int amountD = 1 ;
        final int incrementsDepPerThread = 10000;
        final double expectedDepositor = amountD * numDThreads * incrementsDepPerThread;

        final int numWThreads = 3;
        final int amountW = 1 ;
        final int incrementsWdPerThread = 10000;
        final double expectedWithdrawer = amountW * numWThreads * incrementsWdPerThread;
        final double expectedBalance = expectedDepositor - expectedWithdrawer;
     
    // สร้าง List เพื่อเก็บเทรดทั้งหมด
    ArrayList<Thread> threads = new ArrayList<>();

    // สร้างเทรด 2-3 ตัวสำหรับ ฝากเงิน (Depositor) โดยแต่ละตัวจะฝากเงิน 1 บาท เป็นจำนวน 10,000 ครั้ง
    Thread Depositor = new Thread(new Runnable() {
        @Override
        public void run() {
            for (int i = 0; i < numDThreads; i++) {
                bankAccount.deposit(amountD);
            }
        } 
    });
    for (int j = 0; j < numDThreads; j++) {
         Thread t = new Thread(Depositor);
                threads.add(t);
                t.start();
    }
     //สร้างเทรด 2-3 ตัวสำหรับ ถอนเงิน (Withdrawer) โดยแต่ละตัวจะถอนเงิน 1 บาท เป็นจำนวน 10,000 ครั้ง
    for (int i = 0; i < numWThreads; i++) {
    Thread Withdrawer = new Thread(new Runnable(){
        @Override
        public void run() {
            for (int i = 0; i < incrementsWdPerThread; i++) {
                 bankAccount.withdraw(amountW);
            }
        }
    });
    for (int j = 0; j < numWThreads; j++) {
         Thread t = new Thread(Withdrawer);
                threads.add(t);
                t.start();
    }
        // รอให้ทุกเทรดทำงานจนเสร็จ
        for (Thread t : threads) {
            try {
                // .join() จะทำให้เทรดหลัก (main) หยุดรอจนกว่าเทรด t จะทำงานจบ
                t.join();
            } catch (InterruptedException e) {
                // InterruptedException เป็น Checked Exception ที่ต้องจัดการ
                e.printStackTrace();
            }
        }
    }
     // พิมพ์ผลลัพธ์สุดท้าย
        System.out.println("Expected Balance: " + expectedBalance);
        System.out.println("Actual Balance:   " + bankAccount.getBalance());
        System.out.println("Difference:       " + (expectedBalance - bankAccount.getBalance()));
    }
}