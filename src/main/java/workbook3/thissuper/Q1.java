package main.java.workbook3.thissuper;

import java.util.Scanner;

class Person {
    ///  필드
    String name;
    int age;

    /// 생성자- 매개변수로 받은 값을 필드로 대입
    Person(String name, int age) {
        // TODO: this 사용해 초기화
        // 좌변 : 필드, 우변 : 매개변수
        this.name = name;
        this.age = age;
    }

    ///  printIofo() 메서드
    void printInfo() {
        // TODO: this를 사용하여 필드 출력
        System.out.println(this.name + " " + this.age);
    }
}

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 입력기
        String n = sc.next();       // 이름
        int a = sc.nextInt();       // 나이(정수)

        // Person 객체 생성 (Person(이름, 나이)
        Person p = new Person(n, a);

        // printInfo() 메서드에서 this를 참조해 출력
        p.printInfo();

        sc.close();
    }
}