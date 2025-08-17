package main.java.workbook2.methodcompare;

import java.util.Scanner;

class Statistics {
    // 클래스 변수(static)
    // 모든 인스턴스가 공유하는 누적 값
    static int count = 0;
    static int sum = 0;

    // 인스턴스 메서드
    // 숫자 1개를 추가하고, 공유 누적치 갱신
    void addNumber(int n) {
        // TODO: count와 sum 갱신
        sum += n;
        count++;
    }

    // 클래스 메서드 : 공유 누적치로 평균 계산
    static double average() {
        // TODO: 평균 반환
        if (count == 0) return 0.0;                 // 0으로 나눔 방지
        return sum / (double) count;
    }
}

public class Q5 {                                   // Statistics (클래스 변수 + 평균)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();               // 3 5 10 15

        Statistics stat = new Statistics();

        for (int i = 0; i < n; i++) {
            stat.addNumber(sc.nextInt());
        }

        // TODO: Statistics.average() 출력
        sc.close();
        System.out.println(stat.average());         // 평균 출력
    }
}