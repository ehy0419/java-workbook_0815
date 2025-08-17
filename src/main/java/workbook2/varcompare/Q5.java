package main.java.workbook2.varcompare;

import java.util.Scanner;

class Library {
    // [클래스 변수]
    // 전체 대출된 책 수(모든 이용자 합계, 공유)
    static int totalBooks = 0;          // totalBooks는 전체 대출된 책 수 입니다.

    // [인스턴스 변수]
    // 이 이용자가 대출 중인 책 수(개별)
    int borrowed = 0;                   // borrowed는 각 객체가 대출한 책 수 입니다.

    void borrow(int n) {
        // TODO: borrowed와 totalBooks 증가
        // 방어 로직
        // 대출 수량이 0 이하이면 무시
        if (n <= 0) return;
        borrowed += n;          // 개인 대출 수 증가
        totalBooks += n;        // 전체 대출 수 증가(공유)
    }
    void returnBooks(int n) {
        // TODO: borrowed와 totalBooks 감소
        // 음수 방지
        // 가지고 있는 책보다 많이 반납하면 가능한 만큼만 반납
        int returnAmount = Math.min(n, totalBooks);
        borrowed -= returnAmount;           // 개인 대출 수 감소
        totalBooks -= returnAmount;         // 전체 대출 수 감소(공유)
    }
}

public class Q5 {       // Library (개별 대출 수 vs 전체 대출 합)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Library user = new Library();

        int commands = sc.nextInt();
        for (int i = 0; i < commands; i++) {
            String cmd = sc.next();         // borrow, return 입력
            int n = sc.nextInt();
            if (cmd.equals("borrow")) user.borrow(n);
            else user.returnBooks(n);
        }

        // TODO: user.borrowed와 Library.totalBooks 출력
        // 개인 대출 수와 전체 대출 수 출력
        System.out.println("개인 대출 수: " + user.borrowed + ", " + "전체 대출 수: " + user.totalBooks);

        sc.close();
    }
}
