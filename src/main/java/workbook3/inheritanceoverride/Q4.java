package main.java.workbook3.inheritanceoverride;

import java.util.Scanner;

///  상위 클래스
class Person {
    String name;

    ///  부모 생성자
    Person(String name) {                       // 하위 클래스에서 super(name)으로 초기화
        this.name = name;
    }

    void introduce() {                          // 필요시 하위 클래스에서 오버라이딩
        System.out.println("Hello, I'm " + name + ".");
    }
}

///  하위 클래스
class Student extends Person {

    ///  부모 생성자 가져와서 name 초기화
    Student(String name) {
        super(name);                            // super() 맛보기
    }

    @Override
    void introduce() {
        // TODO: 학생 소개 출력
        System.out.println("안녕하세요, 저는 학생 " + name + "입니다.");
    }
}

class Teacher extends Person {

    ///  부모 생성자 가져와서 name 초기화
    Teacher(String name) {
        super(name);                                // super() 맛보기
    }

    @Override
    void introduce() {
        // TODO: 교사 소개 출력
        System.out.println("안녕하세요, 저는 교사 " + name + "입니다.");
    }
}

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);            // 입력 : student John teacher Alice
        String type1 = sc.next();                       // student
        String name1 = sc.next();                       // John
        String type2 = sc.next();                       // teacher
        String name2 = sc.next();                       // Alice

        // 상위 클래스 Person의 타입에 하위 클래스 Student, Teacher 객체를 담는다
        Person p1 = type1.equals("student")
                ? new Student(name1)
                : new Teacher(name1);
        Person p2 = type2.equals("student")
                ? new Student(name2)
                : new Teacher(name2);

        p1.introduce();
        p2.introduce();

        sc.close();
    }
}