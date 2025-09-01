package main.java.workbook3.accesslevel;

import java.util.Scanner;

class Account {
    ///  private 외부에서 접근하지 못하도록 정보 은닉, 캡슐화
    private int balance;

    // 생성자 - 잔액을 안전하게 주입
    Account(int balance) {
        this.balance = balance;                 // this.balance 필드에 매개변수 balance 대입
    }

    /// public : 공개
    // 입금 - 외부에 접근허용
    public void deposit(int amount) {
        // TODO: balance 증가
        this.balance += amount;                 // 잔액 필드 접근은 클래스 내부에서만 가능
    }

    // 출금 - 외부에 접근허용
    public void withdraw(int amount) {
        // TODO: balance 감소
        this.balance -= amount;
    }

    // 읽기 전용 getBalance() 메서드
    public int getBalance() {
        return balance;                         // 현재 잔액 반환
    }
}

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bal = sc.nextInt();                 // 초기 잔액

        String cmd1 = sc.next();                // 첫 번째 명령 deposit / withdraw
        int amt1 = sc.nextInt();                // 금액

        String cmd2 = sc.next();                // 두 번째 명령 deposit / withdraw
        int amt2 = sc.nextInt();                // 금액

        Account acc = new Account(bal);         // 주어진 초기 잔액으로 계좌 생성 (private 캡슐화)

        if (cmd1.equals("deposit")) {           // 첫 명령이 deposit이면
            acc.deposit(amt1);                  // 입금
        } else {                                // 아니면 withdraw
            acc.withdraw(amt1);                 // 출금
        }
        if (cmd2.equals("deposit")) {
            acc.deposit(amt2);
        } else {
            acc.withdraw(amt2);
        }

        /// 최종 잔액 출력(직접 접근 X, getter 사용)
        System.out.println(acc.getBalance());
        sc.close();
    }
}