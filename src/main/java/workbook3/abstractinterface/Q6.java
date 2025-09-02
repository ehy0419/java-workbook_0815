package main.java.workbook3.abstractinterface;

import java.util.Scanner;

/**
 * 문제 설명
 * 인터페이스 Drawable과 Rotatable을 정의하고
 * 클래스 Square가 두 인터페이스를 모두 구현하여 draw()와 rotate() 메서드를 구현한다.
 * 다른 한 클래스 Circle은 Drawable만 구현한다. 객체를 생성하여 두 메서드를 호출한다.
 * */

/**
 * 조건 : 인터페이스 다중 구현을 이용합니다.
 * */

// 그리기 가능한 타입 인터페이스
interface Drawable {
    void draw();
}

// 회전 가능한 인터페이스
interface Rotatable {
    void rotate();
}

// 정사각형 두 인터페이스 구현
class Square implements Drawable, Rotatable {
    @Override
    public void draw() {
        // TODO: "Square drawn" 출력
        System.out.println("Square drawn");
    }

    @Override
    public void rotate() {
        // TODO: "Square rotated" 출력
        System.out.println("Square rotated");
    }
}

// 원 - 회전만 구현
class Circle implements Drawable {
    @Override
    public void draw() {
        // TODO: "Circle drawn" 출력
        System.out.println("Circle drawn");
    }
}

/**
 * [실행 예시]
 * 입력:
 * square circle
 *
 * 출력:
 * Square drawn
 * Square rotated
 * Circle drawn
 * */

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 두 개의 도형 타입 입력 : square, circle
        String t1 = sc.next();
        String t2 = sc.next();

        // Drawable 타입의 상위 인터페이스 로 변수 생성
        Drawable d1 = t1.equals("square") ? new Square() : new Circle();
        Drawable d2 = t2.equals("square") ? new Square() : new Circle();
        // 정적 타입 : Drawable
        // 실제 타입 : Square, Circle

        /**
         * Drawable d1 = new Circle();
         * 정적(컴파일) 타입: Drawable, 실제(런타임) 타입: Circle
         * 정적 타입: 변수 선언에 적힌 타입. 컴파일러가 “보는” 타입이라서, 이 타입에 없는 메서드는 직접 호출 불가.
         * 실제 타입: new로 만들어진 객체의 실제 클래스/인터페이스. 메서드 오버라이딩은 실제 타입 기준으로 실행.
         * */

        // 첫 번째 객체 draw() 호출
        d1.draw();

        // d1이 Rotatable 인터페이스(또는 그 하위 타입)를 실제로 구현한 객체인지 확인
        if (d1 instanceof Rotatable) {
            // TODO: d1 객체를 활용하여 rotate() 메서드를 호출한다.
            // 명시적 캐스팅 이유
            // d1의 정적 타입은 Drawable이므로 rotate()가 `보이지 않음`
            // 여기서 rotate() = Rotatable의 메서드가 컴파일러에게는 안 보임
            // 그래서 Rotatable로 다운캐스팅 해서 보이게 만든 뒤 호출
            System.out.println("실행됨");
            ((Rotatable) d1).rotate();
        } else {
            System.out.println("실행 안 됨");
        }

        // 두 번째 객체 draw() 호출
        d2.draw();

        // d2이 Rotatable 인터페이스(또는 그 하위 타입)를 실제로 구현한 객체인지 확인
        if (d2 instanceof Rotatable) {
            // TODO: d2 객체를 활용하여 rotate() 메서드를 호출한다.
            System.out.println("실행됨");
            ((Rotatable) d2).rotate();
        } else {
            System.out.println("실행 안 됨");
        }

        /**
         * 업캐스팅 vs. 다운캐스팅
         *
         * 업캐스팅(자식 → 부모): 자동(암묵적)으로 됨.
         * Circle → Drawable
         * Drawable d1 = new Circle();
         *
         * 다운캐스팅(부모 → 자식): 명시적 캐스팅 필요. 잘못하면 ClassCastException.
         * Rotatable rotatable = (Rotatable) drawable;
         * */
    }
}
