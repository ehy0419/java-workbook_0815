package main.java.workbook3.exception;

import java.util.Scanner;

/**
 * 문제 설명
 * 두 정수를 입력받아 나눗셈 결과를 출력하는 프로그램을 작성하되,
 * 0으로 나누면 ArithmeticException을 catch하여 “Division by zero”를 출력한다.
 * */

/**
 * 조건
 * try-catch 블록을 사용합니다.
 * */

/**
 * [실행 예시]
 * 입력
 * 4 0
 * 출력
 * Division by zero
 * */

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 두 정수 입력
        int a = sc.nextInt();
        int b = sc.nextInt();

        try {   /** 예외가 발생할 수 있는 부분 */
            // TODO: a/b 결과 출력
            int c = a / b;                      // 여기서 b 가 0 일 때 예외 처리
            System.out.println(c);              // 예외 처리 없으면 출력
        } catch (ArithmeticException e) {       // 0으로 나누면 ArithmeticException 발생
            System.out.println("Division by zero");
        }
        sc.close();

        /**
         * 추가 공부 해보기!
         * RuntimeException
         * Exception
         * */
    }
}
