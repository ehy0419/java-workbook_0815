package main.java.workbook3.polymorphism;

import java.awt.*;
import java.util.Scanner;

/**
 * 문제 설명
 * Shape 추상 클래스와 이를 상속한 Circle, Square 클래스에서
 * 배열을 통해 다형적으로 area()를 호출하여 각각의 넓이를 출력하는 프로그램을 작성하시오.
 * */

/**
 * 조건
 * area()를 각 클래스에서 오버라이딩합니다.
 * */

// Shape 도형의 공통 인터페이스
    // area() 메서드는 도형마다 다르게 계산하기.
abstract class Shape {
    abstract double area();
}

// 원: 반지름 r를 생성자에서 받아 넓이를 계산
class Circle extends Shape {
    double r;

    Circle(double r) {
        this.r = r;         // 반지름 r을 매개변수 -> 생성자로 받아서 필드 초기화
    }

    @Override
    double area() {
        return Math.PI * r * r;     // 원의 넓이 : 파이 * r 제곱
    }
}

// 사격형 : 한 변 s 를 받아 넓이를 계산
class Square extends Shape {
    double s;

    Square(double s) {
        this.s = s;         // 한 변 s을 매개변수 -> 생성자로 받아서 필드 초기화
    }

    double area() {
        return s * s;       // 사각형의 넓이 : s 제곱
    }
}

/**
 * [실행 예시]
 * 입력:
 * circle 2 square 3 circle 1
 * 출력:
 * 12.566370614359172
 * 9
 * 3.141592653589793
 * */

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 부모 타입의 배열
        Shape[] list = new Shape[3];

        // 3번 순회, circle, square 을 읽어서 객체 생성
        for (int i = 0; i < 3; i++) {
            String type = sc.next();

            if (type.equals("circle")) {
                list[i] = new Circle(sc.nextDouble());  // 반지름을 입력 받아 배열 저장
            } else {
                list[i] = new Square(sc.nextDouble());  // 한 변을 입력 받아 배열 저장
            }
        }

        // 다형성 : 동일한 area() 메서드이지만 다른 타입의 구현이 나타남.
        for (Shape s : list) {
            System.out.println(s.area());
        }
        sc.close();
    }
}