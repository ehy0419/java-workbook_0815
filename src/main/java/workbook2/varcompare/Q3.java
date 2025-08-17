package main.java.workbook2.varcompare;

import java.util.Scanner;

class Student {

    // [클래스 변수]
    // 생성된 학생 수 누적
    static int studentCount = 0;

    // [인스턴스 변수]
    // 학생 고유 id와 이름
    int id;
    String name;

    Student(String name) {
        // TODO: studentCount 증가 후 id에 할당
        // 1) 학생 1명 생성할 때마다 학생 누적 카운트는 증가
        studentCount++;

        // 2) 증가된 누적 카운트를 이 학생의 고유 id로 사용
        this.id = studentCount;
        this.name = name;
    }
}

public class Q3 {       // Student (static 누적 + id 부여)
    public static void main(String[] args) {
        // 자원 관리 체크
        Scanner sc = new Scanner(System.in);

        // 학생 수 n
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            Student stu = new Student(name);
            System.out.println(stu.name + " " + stu.id);
        }

        // 자원 관리 확인
        sc.close();
    }
}