package main.java.workbook3.abstractinterface;

import java.util.Scanner;

/**
 * 문제 설명
 * 인터페이스 Movable에 move() 메서드를 선언하고
 * 클래스 Robot과 Car에서 이 인터페이스를 구현하여 각각 이동 메시지를 출력한다.
 * 여러 객체를 만들어 move()를 호출한다.
 * */

// 인터페이스는 다형성을 위한 타입으로 사용된다.
interface Movable {
    void move();
}

class Robot implements Movable {
    @Override
    public void move() {
        // TODO: "Robot moves" 출력
        System.out.println("Robot moves");
    }
}

class Car implements Movable {
    @Override
    public void move() {
        // TODO: "Car moves" 출력
        System.out.println("Car moves");
    }
}

/**
 * [실행 예시]
 * 입력:
 * robot car robot
 *
 * 출력:
 * Robot moves
 * Car moves
 * Robot moves
 * */

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Movable 타입 배열을 크기 3으로 설정
        // 인터페이스 구현체를 저장하는 상자 선언?
        Movable[] objs = new Movable[3];

        // 3회 반복 입력
        for (int i = 0; i < 3; i++) {   // 입력이 Robot 인지, Car 인지에 따라 다른 구현체 생성
            String t = sc.next();
            objs[i] = t.equals("robot") ? new Robot() : new Car();
            // t.equals("robot") ? A : B 는 삼항 연산자.
            // 조건이 참이면 new Robot(), 아니면 new Car()를 만들어
            // 다형성(인터페이스 Movable 참조)에 담습니다.
        }

        /// 오랜만에 보는 향상된 for문 배열 - 다형성 호출 3번 반복
        /// for (타입 변수 : 배열/컬렉션) 은 내부적으로 순차적으로 계산하며
        /// 각 원소를 변수에 담아 본문을 실행합니다.
        for (Movable m : objs) {
            m.move();                 // 다형성: 실제 객체 타입(Robot/Car)의 move() 메서드 실행
        }

        /**
         * 일반 for 문
         * for (int i = 0; i < objs.length; i++) {
         *     Movable m = objs[i];  // 각 원소 꺼내기
         *     m.move();             // 다형성: 실제 객체 타입(Robot/Car)의 move() 메서드 실행
         * }
         * */

        /**
         * while 문
         * int i = 0;
         * while (i < objs.length) {
         *     Movable m = objs[i];
         *     m.move();
         *     i++;
         * }
         * */

        /**
         * 배열 대신에 List를 사용하면,,
         * List<Movable> objs = new ArrayList<>(3);
         *
         * for (int i = 0; i < 3; i++) {     // 입력으로 robot/car를 받아 구현체 추가
         *     String text = sc.next();
         *     objs.add(text.equals("robot") ? new Robot() : new Car());
         * }
         *
         * for (Movable m : objs) {         // for-each (List 대상)
         *     m.move();
         * }
         * */

        sc.close();
    }
}