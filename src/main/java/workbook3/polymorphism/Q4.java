package main.java.workbook3.polymorphism;

import java.util.Scanner;

/**
 * 문제 설명
 * 인터페이스 Renderer를 정의하고
 * SquareRenderer와 CircleRenderer가 구현하여 다형적으로 render()를 호출한다.
 * */

/**
 * 조건
 * 인터페이스 타입 배열을 사용하여 render()를 호출합니다.
 * */

// 인터페이스는 구현 클래스가 render() 메서드를 제공한다.
interface Renderer {
    void render();
}

// 사각형 렌더러?
class SquareRenderer implements Renderer {
    @Override
    public void render() {
        System.out.println("Render square");
    }
}

// 원 렌더러?
class CircleRenderer implements Renderer {
    @Override
    public void render() {
        System.out.println("Render circle");
    }
}

/**
 * [실행 예시]
 * 입력:
 * square circle square
 * 출력:
 * Render square
 * Render circle
 * Render square
 * */

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // TODO: 배열의 크기가 3인 Renderer 인터페이스 타입 배열을 선언, 변수명은 arr
        Renderer[] arr = new Renderer[3];

        // 3회 입력 : circle 이면, CircleRenderer square 이면 SquareRenderer
        for (int i = 0; i < 3; i++) {
            String t = sc.next();
            // TODO: t 입력값이 "square"인 경우 SquareRenderer 타입 객체 아니면 CircleRenderer 타입 객체를 arr 배열에 추가합니다.
            arr[i] = t.equals("square") ? new SquareRenderer() : new CircleRenderer();
        }

        /**
         * Q2 참고
         * for (int i = 0; i < 3; i++) {
         *     String type = sc.next();
         *     arr[i] = type.equals("java") ? new JavaLanguage() : new PythonLanguage();
         * }
         * */

        // TODO: arr 배열에 추가된 객체들의 render() 메서드를 호출합니다.
        // 다형성!
        for (Renderer r : arr) {
            r.render();             // render 타입으로 호출!
        }

        /**
         * Q2 참고
         * for (Language lang : arr) {
         *             lang.displayInfo();
         *         }
         * */
        sc.close();
    }
}
