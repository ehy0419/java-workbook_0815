package main.java.workbook3.accesslevel;

import java.util.Scanner;

class Student {
    private String name;                // 외부에서 직접 접근 불가

    public void setName(String name) {  // 외부에서 쓰기 허용
        // TODO: name 설정
        this.name = name;               // this.name에 매개변수 name 대입
    }

    public String getName() {           // 외부에서 읽기 허용
        // TODO: name 반환
        return this.name;               // 현재 name 값을 반환
    }
}

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.next();               // 이름 1개 입력

        ///  Student 클래스 - 인스턴스화
        Student s = new Student();
        s.setName(n);                       // setter로 값 설정(직접 접근 금지)
        System.out.println(s.getName());    // getter로 값 읽어 출력

        sc.close();
    }
}