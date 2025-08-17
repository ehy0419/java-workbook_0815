package main.java.workbook2.methodcompare;

import java.util.Scanner;

class MathUtil {
    // 클래스 메서드
    // 상태 불필요 → static
    static int square(int n) {
        // TODO: n의 제곱 반환
        return n * n;
    }

    // 인스턴스 메서드
    int cube(int n) {
        // TODO: n의 세제곱 반환
        return n * n * n;
    }
}

public class Q2 {               // MathUtil (제곱/세제곱)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int sq = MathUtil.square(n);        // static 호출

        MathUtil util = new MathUtil();     // 인스턴스 객체 생성
        int cu = util.cube(n);              // 인스턴스 메서드 호출
        // TODO: sq와 cu 출력

        System.out.println(sq + " " + cu);
        sc.close();
    }
}
