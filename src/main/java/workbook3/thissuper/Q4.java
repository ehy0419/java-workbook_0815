package main.java.workbook3.thissuper;

import java.util.Scanner;

/// 부모 클래스
class Employee {
    String name, dept;      // 이름, 소속 부서
    int salary;             // 연봉

    // 부모 생성자
    Employee(String name, String dept, int salary) {
        // TODO: 필드 초기화
        this.name = name;       // 현재 인스턴스의 name 초기화
        this.dept = dept;       // 현재 인스턴스의 dept 초기화
        this.salary = salary;   // 현재 인스턴스의 salary 초기화
    }

    // printInfo() 메서드
    void printInfo() {
        System.out.print("Name: " + name + ", Dept: " + dept + ", Salary: " + salary);
    }
}

///  자식 클래스
class Manager extends Employee/* TODO: Employee 상속 */ {
    String team;            // 팀 정보 추가

    /// 자바의 유교문화 ㅋㅋㅋ
    // 자식 생성자: 먼저 부모 상태 초기화 → 그 다음 자신의 필드 초기화
    Manager(String name, String dept, int salary, String team) {
        // TODO: super() 호출 및 team 초기화
        super(name, dept, salary);      // 부모 생성자 호출로 공통 필드 세팅
        this.team = team;               // 자식 고유 필드 세팅
    }

    // 부모 클래스 employee 정보 출력 후 자식 클래스 manager 정보 출력
    @Override
    void printInfo() {
        // TODO: super.printInfo() 호출 후 팀 정보 출력
        super.printInfo();                        // 부모의 출력 형식 재사용
        System.out.println(", Team: " + team);    // 이어서 팀 정보 출력 + 개행
    }
}

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.next();       // 이름
        String d = sc.next();       // 부서
        int s = sc.nextInt();       // 연봉
        String t = sc.next();       // 팀

        ///  Manager 정보 출력
        Manager m = new Manager(n, d, s, t);
        m.printInfo();
        sc.close();
    }
}
