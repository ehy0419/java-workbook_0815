package main.java.workbook3.polymorphism;

import java.util.Scanner;

/**
 * 문제 설명
 * Animal 배열을 생성하여 Dog와 Cat 객체를 저장하고
 * 반복문을 통해 sound() 메서드를 호출하여 서로 다른 소리를 출력한다.
 * */

/**
 * 조건
 * 부모 타입 배열에 자식 객체를 저장하여 다형성을 확인합니다.
 * */

///  추상 클래스는 공통 인터페이스 규칙을 정의하고, 구현은 자식에게 맡긴다.
abstract class Animal {
    ///  추상 메서드 : 모든 동물은 소리를 낸다
    abstract void sound();
}

// Dog 는 Animal 을 상속하고 sound() 를 오버라이드 한다.
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Woof");
    }
}

// Cat 는 Animal 을 상속하고 sound() 를 오버라이드 한다.
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Meow");
    }
}

/**
 * [실행 예시]
 * 입력:
 * dog cat dog
 * 출력:
 * Woof
 * Meow
 * Woof
 * */

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ///  업캐스팅
        // 부모(상위) 타입 Anmial 배열에 자식(하위) 객체를 담기
        Animal[] animals = new Animal[3];

        // 3개의 입력을 받아 'dog' 이면 Dog, 'cat' 이면 Cat 을 생성한 후 배열 animals에 저장
        for (int i = 0; i < 3; i++) {
            String t = sc.next();
            animals[i] = t.equals("dog") ? new Dog() : new Cat();
        }

        // 동일한 메서드 sound()를 하지만, 타입에 따라 다른 구현이 나타남.
        for (Animal a : animals) {
            a.sound();
        }
        sc.close();
    }
}
