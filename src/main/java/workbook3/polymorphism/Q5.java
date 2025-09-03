package main.java.workbook3.polymorphism;

import java.util.Scanner;

/**
 * 문제 설명
 * Polygon 클래스를 상속한 Triangle, Rectangle 두 클래스가 perimeter()와 area() 메서드를 오버라이딩한다.
 * 사용자가 도형의 종류와 크기를 입력하면 다형적으로 면적과 둘레를 출력한다.
 * */

/**
 * 조건
 * Polygon은 추상 클래스로 area()와 perimeter()를 추상 메서드로 선언합니다.
 * */

// Polygon 다각형
    // 모든 다각형이 공통으로 제공해야 하는 인터페이스 규칙
abstract class Polygon {
    abstract double area();
    abstract double perimeter();
}

// 삼각형 세 변 a, b, c
class Triangle extends Polygon {
    double a, b, c;

    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double area() {             // 넓이
        return Math.sqrt(perimeter() / 2 * (perimeter() / 2 - a) * (perimeter() / 2 - b) * (perimeter() / 2 - c));
    }

    @Override
    double perimeter() {        // 둘레 구하기
        return a + b + c;
    }
}

// 사각형 : 가로 * 세로
class Rectangle extends Polygon {
    double w, h;

    Rectangle(double w, double h) {
        this.w = w;
        this.h = h;
    }

    @Override
    double area() {
        return w * h;
    }

    @Override
    double perimeter() {
        return 2 * (w + h);
    }
}

/**
 * [실행 예시]
 * 입력:
 * 2
 * triangle 3 4 5
 * rect 4 5
 * 출력:
 * 6.0 12.0
 * 20.0 18.0
 * */

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();                   // 도현 개수?

        for (int i = 0; i < k; i++) {
            String type = sc.next();               // 도형 종류 triangle, rect
            // TODO: 입력받은 t의 값에 따라 Polygon 타입의 참조변수 p 에 알맞은 구현체를 넣어(참조해)줍니다.
            Polygon p;

            /// System.out.println(p.area() + " " + p.perimeter());
            /// 변수 'p'이(가) 초기화되지 않았을 수 있습니다. -> 문제로 주석
            // TODO: triangle은 세변 a, b, c를 입력받습니다.
            /// switch
            /// Q6 하다가 적용해보기
            switch (type) {      // t로 하면 조건식이 true 인지, type 인지 헷갈려서 type으로 설정
                case "triangle": {
                    double a = sc.nextDouble();
                    double b = sc.nextDouble();
                    double c = sc.nextDouble();
                    p = new Triangle(a, b, c);
                    break;
                }

            /// if - else if 문
//            if (type.equals("triangle")) {
//                double a = sc.nextDouble();
//                double b = sc.nextDouble();
//                double c = sc.nextDouble();
//                p = new Triangle(a, b, c);
//            }

            // TODO: rect은 넓이(w)와 높이(h) 값을 입력받습니다.
            /// switch version1
                case "rectangle":
                case "rect": {
                    double w = sc.nextDouble();
                    double h = sc.nextDouble();
                    p = new Rectangle(w, h);
                    break;
                }
                default:
                    System.out.println("⚠️ 지원하지 않는 도형입니다.");
                    continue;
            }

            ///  if - else if 문
//            else if (type.equals("rectangle")) {
//                double w = sc.nextDouble();
//                double h = sc.nextDouble();
//                p = new Rectangle(w, h);
//            }
            /**
             * 추상 클래스와 인터페이스 Q3 참조
             *  if (type1.equals("rect")) {
             *             double w = sc.nextDouble();
             *             double h = sc.nextDouble();
             *             s = new Rectangle(w, h);
             *
             *         } else {
             *             double a = sc.nextDouble();
             *             double b = sc.nextDouble();
             *             double c = sc.nextDouble();
             *             s = new Triangle(a, b, c);
             *         }
             * */

            // TODO: System.out.println(p.area() + " " + p.perimeter()); 를 선언하여 면적과 둘레를 출력한다.
            System.out.println(p.area() + " " + p.perimeter());
        }
    }
}