package main.java.workbook3.polymorphism;

import java.util.Scanner;

/**
 * 문제 설명
 * Language 클래스를 상속한 JavaLanguage와 PythonLanguage 클래스를 설계하고
 * 배열을 사용하여 다형적으로 displayInfo()를 호출한다.
 * */

/**
 * 조건
 * displayInfo()는 각 언어에 맞는 메시지를 출력합니다.
 * */

// 공통 인터페이스
abstract class Language {
    abstract void displayInfo();
}

class JavaLanguage extends Language {
    @Override
    void displayInfo() {
        System.out.println("This is Java language");    // 자바 언어 입니다
    }
}

class PythonLanguage extends Language {
    @Override
    void displayInfo() {
        System.out.println("This is Python language");  // 파이썬 언어 입니다
    }
}

/**
 * [실행 예시]
 * 입력:
 * java python java
 * 출력:
 * This is Java language
 * This is Python language
 * This is Java language
 * */

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 부모 타입 배열에 서로 다른 구현체를 저장합니다.
        Language[] arr = new Language[3];

        // 입력되는 자식 타입에 따라 구현체 생성
        for (int i = 0; i < 3; i++) {
            String type = sc.next();
            arr[i] = type.equals("java") ? new JavaLanguage() : new PythonLanguage();
        }

        // 동일한 displayInfo() 메서드지만
        // 자식 타입에 따라 오버라이드 된 메서드 실행
        for (Language lang : arr) {
            lang.displayInfo();
        }
        sc.close();
    }
}
