package main.java.workbook3.accesslevel;

import java.util.Scanner;

class BankAccount {
    public String accountNo;                // 계좌번호는 공개 정보
    private int balance;                    // 잔액은 은닉
    private String password = "1111";       // 간단한 비밀번호??

    // 계좌 생성
    BankAccount(String accountNo, int balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    // 비밀번호 인증
    public int getBalance(String inputPw) {
        // TODO: 비밀번호가 맞으면 balance 반환, 아니면 -1 반환
        if (this.password.equals(inputPw)) {
            return this.balance;
        }
        // 다르면 음수(-1)로 반환
        return -1;
    }
}

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);    // 입력 : 12345 1000
        String accNo = sc.next();       // 계좌 번호?
        int bal = sc.nextInt();         // 계좌 잔액

        // 계좌 생성
        BankAccount acc = new BankAccount(accNo, bal);

        String cmd1 = sc.next();        // 첫 번째 명령
        String pw1 = sc.next();         // 첫 번째 명령 비밀번호 입력
        if (cmd1.equals("get")) {           // 명령이 get 일 때,
            int res = acc.getBalance(pw1);  // 비밀번호 인증
            System.out.println(res >= 0 ? res : "비밀번호 오류");
        }

        String cmd2 = sc.next();        // 두 번째 명령
        String pw2 = sc.next();         // 두 번째 명령 비밀번호 입력
        if (cmd2.equals("get")) {
            int res = acc.getBalance(pw2);
            System.out.println(res >= 0 ? res : "비밀번호 오류");
        }
    }
}