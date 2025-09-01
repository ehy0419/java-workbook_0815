package main.java.workbook3.accesslevel;

import java.util.Scanner;

class Employee {
    public String name;             // 이름은 공개
    private int salary;             // 연봉은 미공개

    ///  생성자 : 이름과 연봉 초기화
    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    // getSalary() 메서드
    public int getSalary() {
        return salary;
    }

    ///  연봉 증가
    // setSalary() 메서드
    public void setSalary(int salary) {
        // TODO: salary 설정
        this.salary = salary;
    }
}

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String n1 = sc.next();          // 이름
        int s1 = sc.nextInt();          // 연봉
        String n2 = sc.next();          // 이름
        int s2 = sc.nextInt();          // 연봉
        int raise = sc.nextInt();       // 연봉 증가

        Employee e1 = new Employee(n1, s1);     // 첫 번째 직원
        Employee e2 = new Employee(n2, s2);     // 두 번째 직원

        // 첫 번째 직원 연봉을 se
        e1.setSalary(e1.getSalary() + raise);
        System.out.println(e1.getSalary() + " " + e2.getSalary());
    }
}
