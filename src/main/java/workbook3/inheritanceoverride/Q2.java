package main.java.workbook3.inheritanceoverride;

import java.util.Scanner;

///  추상클래스
abstract class Shape {
    // 추상클래스는 직접 인스턴스화 불가. 인터페이스의 규칙 역할
    abstract void draw();
    // 하위 클래스가 반드시 구현
}

class Circle extends Shape {                // 원 그리기
    @Override
    void draw() {
        // TODO: "Draw Circle" 출력
        System.out.println("Draw Circle");
    }
}

class Rectangle extends Shape {             // 사각형 그리기
    @Override
    void draw() {
        // TODO: "Draw Rectangle" 출력
        System.out.println("Draw Rectangle");
    }
}

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);    // 3개 입력 구간
        Shape[] arr = new Shape[3];             // Shape 타입을 담을 수 있는 배열

        for (int i = 0; i < 3; i++) {           // 3회 반복
            String type = sc.next();            // circle 또는 rect
            if (type.equals("circle")) {        // circle 이라면
                arr[i] = new Circle();          // circle
            } else {
                arr[i] = new Rectangle();       // 아니면 rectangle
            }
        }
        for (Shape s : arr) {                   // 부모 클래스 반복
            s.draw();                           // draw() 메서드 출력
        }
        sc.close();
    }
}