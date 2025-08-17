package main.java.workbook2.methodcompare;

import java.util.Scanner;

class Calculator {
    // 클래스 메서드(static)
    // 객체 생성 없이 "클래스명.메서드()"로 호출
    static int add(int a, int b) {
        // TODO: 덧셈 결과 반환
        return a + b;
    }

    // 인스턴스 메서드
    // 특정 객체(인스턴스)의 동작으로 호출
    int multiply(int a, int b) {
        // TODO: 곱셈 결과 반환
        return a * b;
    }
}

public class Q1 {           // Calculator (static vs instance)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 첫 번째 정수 입력
        int x = sc.nextInt();
        // 두 번째 정수 입력
        int y = sc.nextInt();

        // static 메서드는 "클래스명.메서드()"로 호출
        int sum = Calculator.add(x, y);

        // 인스턴스 메서드는 "객체참조.메서드()"로 호출 → 객체 생성 필요
        Calculator calc = new Calculator();
        int prod = calc.multiply(x, y);

        // TODO: sum과 prod 출력
        System.out.println(sum + " " + prod);

        sc.close();
    }
}
