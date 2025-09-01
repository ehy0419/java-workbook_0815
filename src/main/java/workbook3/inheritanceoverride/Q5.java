package main.java.workbook3.inheritanceoverride;

import java.util.Scanner;

abstract class Account {
    int balance;                                        // 잔액 - 정수 처리

    ///  생성자
    Account(int balance) {                              // 초기 잔액 설정
        this.balance = balance;
    }

    /** 기본 입금: 수수료·이자 없음 */
    void deposit(int amount) {                          // 입금 공통 동작
        balance += amount;
    }

    /** 기본 인출: 수수료·이자 없음 */
    void withdraw(int amount) {                         // 출금 공통 동작
        balance -= amount;
    }
}
///  입금 시
class SavingsAccount extends Account {
    SavingsAccount(int balance) {
        super(balance);
    }

    /** 입금 시 5 % 이자 포함 */
    @Override
    void deposit(int amount) {
        // TODO: 5 % 이자 포함 로직 작성

        /**
         * 입금 시 잔액 전체에 5% 이자 적용(예시: 1000에 500 입금 → (1000+500)*1.05=1575)
         * */

        super.deposit(amount);                          // 기본 입금 적용 : balance += amount;
        balance = (int) Math.round(balance * 1.05);     // 즉시 이자 반영(반올림)

    }
}

///  출금 시
class CheckingAccount extends Account {
    CheckingAccount(int balance) {
        super(balance);
    }

    /** 인출 시 1 % 수수료 차감 */
    @Override
    void withdraw(int amount) {
        // TODO: 1 % 수수료 차감 로직 작성

        /**
         * 인출 시 1% 수수료 동시 차감(예: 100 인출 → 수수료 1)
         * */

        int fee = (int) Math.round(amount * 0.01);     // 수수료 계산(반올림)
        super.withdraw(amount + fee);           // 기본 인출에 수수료까지 합산 차감
    }
}

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /* ---------- 계좌 생성 ---------- */
        String kind = sc.next();                    // "saving" or "checking"
        int initBal = sc.nextInt();                 // 초기 잔액 확인

        // TODO: 아래 [알맞은 타입 선언]에 알맞은 타입을 선언 후 주석 해제
        Account acc = kind.equals("saving")
                ? new SavingsAccount(initBal)
                : new CheckingAccount(initBal);

        /* ---------- 명령 반복 ---------- */
        while (sc.hasNext()) {
            String cmd = sc.next();                 // deposit / withdraw
            int amount = sc.nextInt();              // 금액 입력

            // TODO: 계좌 생성 주석 해제 후 아래 주석 해제
            if (cmd.equals("deposit")) {            // 입금
                 acc.deposit(amount);               // 이자 반영 및 기본 입금
            } else {                                // 인출
                 acc.withdraw(amount);              // 수수료 반영 및 기본 출금
            }
             System.out.println(acc.balance);       // 현재 잔액 출력

//            // 1475 출력 후 종료 안됨.
//            if (!sc.hasNextInt()) break;
        }

        sc.close();
    }
}
