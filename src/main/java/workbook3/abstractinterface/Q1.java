package main.java.workbook3.abstractinterface;

import java.util.Scanner;

/**
 * 추상 클래스
 * 직접 인스턴스화할 수 없고(컴파일은 되나 new Animal() 불가)
 * 최소 1개 이상의 추상 메서드를 가질 수 있음
 * */

/**
 * 인터페이스는 모든 메서드가 추상적이며,
 * 여러 인터페이스 구현을 통해 다중 상속을 흉내낼 수 있습니다.
 * */

/// 문제 설명
/// 추상 클래스 Animal을 설계하여 추상 메서드 sound()를 선언하고,
/// Cat과 Dog 클래스가 이를 상속하여 각각 “Meow”, “Woof”를 출력하도록 구현한다.
abstract class Animal {
    // Animal 은 인스턴스화 할 수 없다.

    /**
     * 추상 메서드
     * 본문이 없으며, 하위 클래스에서 반드시 구현해야 함
     * */
    abstract void sound();
}

// Cat은 Animal의 하위 타입이며, sound("Meow")를 실제 동작으로 오버라이딩한다
class Cat extends Animal {
    @Override
    void sound() {
        // TODO: "Meow" 출력
        System.out.println("Meow 귀여워냥");
    }
}

// Dog도 Animal의 하위 타입으로, sound("Woof") Dog의 동작을 정의한다
class Dog extends Animal {
    @Override
    void sound() {
        // TODO: "Woof" 출력
        System.out.println("Woof 귀여워멍");
    }
}

/**
 * [실행 예시]
 * 입력:
 * cat dog
 *
 * 출력:
 * Meow
 * Woof
 * */

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a1 = sc.next();      // 첫 번째 동물 문자열 입력 (예: "cat" 또는 "dog")
        String a2 = sc.next();      // 두 번째 동물 문자열 입력

        // 삼항 연산자로 입력 값에 따라 Cat 또는 Dog 인스턴스를 생성 (다형성: Animal 타입 변수로 참조)
        Animal animal1 = a1.equals("cat") ? new Cat() : new Dog();
        Animal animal2 = a2.equals("cat") ? new Cat() : new Dog();

        // Cat/Dog 타입에 따라 각기 다른 sound()가 호출됨
        animal1.sound();    // a1이 cat이면 "Meow", 아니면 "Woof"
        animal2.sound();    // a2에서 결정

        sc.close();
    }
}