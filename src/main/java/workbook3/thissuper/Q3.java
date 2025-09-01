package main.java.workbook3.thissuper;

import java.util.Scanner;

// 부모 클래스
class Animal {
    // 동물 이름
    String name;

    // Animal 생성자 - 동물 이름을 매개변수로 받는 생성자
    Animal(String name) {
        System.out.println("Animal constructor");   // 부모 생성자 호출 확인
        this.name = name;                           // name 초기화
    }
}

// 자식 클래스 Dog - 부모 Animal 상속
class Dog extends Animal/* TODO: Animal 클래스 상속 */ {
    Dog(String name) {
        // TODO: super() 호출
        // super(name)으로 부모 생성자부터 호출
        super(name);                                // 반드시 생성자 첫 줄에서 부모 생성자 호출 → 부모 상태 먼저 완성
        System.out.println("Dog constructor");      // 자식 생성자 호출 확인
    }
}

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        // 입력기
        String n = sc.next();                       // 강아지 이름 Buddy

        /// Dog 생성자 → super(name) → Animal 생성자부터 실행
         Dog dog = new Dog(n);
         // TODO: Dog 클래스 완성 후 아래 주석 해제
          System.out.println(dog.name);             // 부모 클래스 상속된 name 출력
          sc.close();
    }
}