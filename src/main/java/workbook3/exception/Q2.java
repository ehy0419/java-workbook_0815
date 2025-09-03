package main.java.workbook3.exception;

import java.util.Scanner;

/**
 * 문제 설명
 * 배열의 인덱스를 입력받아 해당 요소를 출력하는 프로그램을 작성하되,
 * 범위를 벗어나면 ArrayIndexOutOfBoundsException을 catch하여 “Index out of bounds”를 출력한다.
 * */

/**
 * 조건
 * 배열 길이는 두 번째 입력 값이며, 범위를 벗어난 인덱스를 입력할 수 있습니다.
 * */

/**
 * [실행 예시]
 * 입력
 * 3
 * 1 2 3
 * 5
 * 출력
 * Index out of bounds
 * */

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 배열 길이 n 설정
        int n = sc.nextInt();

        // n 크기의 배열 생성
        int[] arr = new int[n];

        // n 번 순회
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        try {
            // TODO: index 입력 받기
            int index = sc.nextInt();               // 인덱스 입력

            // TODO: arr[index] 출력
            System.out.println(arr[index]);         // 배열[index] 범위를 벗어나면 예외 처리
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index out of bounds");
        }
        sc.close();

        /**
         * 알아보자!
         * 예외 처리는 사후 관리를 하는 것으로 보아, 사전에 위기 관리를 하는 것은 무엇이 있나?
         * IndexOutOfBoundsException과 ArrayIndexOutOfBoundsException 차이
         * */
    }
}