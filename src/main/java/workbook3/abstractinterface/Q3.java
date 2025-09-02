package main.java.workbook3.abstractinterface;

import java.util.Scanner;

/**
 * 문제 설명
 * 추상 클래스 Shape에 추상 메서드 perimeter()를 선언하고
 * Rectangle과 Triangle 클래스를 설계하여 둘레를 계산하도록 구현한다.
 * */

/// 도형의 공통 인터페이스를 추상 클래스로 제공
/// 둘레 계산은 도형별로 다름 → 추상 메서드로 선언
abstract class Shape {
    abstract double perimeter();        // 둘레
}

// 직사각형: 둘레 = 2 * (w + h)
class Rectangle extends Shape {
    double w, h;        // 너비와 높이 저장

    Rectangle(double w, double h) {
        // 생성자 파라미터를 필드에 대입
        this.w = w;
        this.h = h;
    }

    @Override
    double perimeter() {
        // TODO: 둘레 계산
        return 2 * (w + h);
    }
}

// 삼각형: 둘레 = a + b + c ( 세 변의 합)
class Triangle extends Shape {
    double a, b, c;

    Triangle(double a, double b, double c) {
        // 세 변(생성자 파라미터)을 필드에 대입
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double perimeter() {
        // TODO: 둘레 계산
        return a + b + c;
    }
}

/**
 * [실행 예시 1]
 * 입력:
 * rect 3 4
 * 출력:
 * 14
 *
 * [실행 예시 2]
 * 입력:
 * tri 3 4 5
 * 출력:
 * 12
 * */

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type1 = sc.next();               // 도형 종류 판별 : rect 또는 tri

        Shape s;                                // 상위 타입의 변수 선언

        /// 분기 1 직사각형이면 w 와 h를 읽고 직사각형 Rectangle 생성
        if (type1.equals("rect")) {
            double w = sc.nextDouble();
            double h = sc.nextDouble();
            s = new Rectangle(w, h);

            ///  분기 2 삼각형이면 a, b, c를 읽고 Triangle 생성
        } else {
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();
            s = new Triangle(a, b, c);
        }

        System.out.println(s.perimeter());
        sc.close();
    }
}
