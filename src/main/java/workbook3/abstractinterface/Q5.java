package main.java.workbook3.abstractinterface;

import java.util.Scanner;

/**
 * 문제 설명
 * 추상 클래스 Employee에 추상 메서드 calculateSalary()를 선언하고
 * FullTimeEmployee와 PartTimeEmployee가 이를 상속하여 급여를 계산한다.
 * 정규직 급여 = 기본급 + 보너스
 * 시간제 급여 = 시간당 급여 × 근무시간.
 * */

/**
 * 조건
 * 사용자 입력에 따라 적절한 객체를 생성하고 calculateSalary()를 호출합니다.
 * */

/// 직원 급여 계산을 추상화하자
/// 각 고용 형태별로 계산 방식이 다르므로 추상 메서드로 구분한다.
abstract class Employee {
    abstract double calculateSalary();
}

///  꿈 같은 정규직 : 급여 = 기본급 + 보너스
class FullTimeEmployee extends Employee {
    double base, bonus;

    FullTimeEmployee(double base, double bonus) {
        this.base = base;       // 기본급
        this.bonus = bonus;     // 보너스
    }

    @Override
    double calculateSalary() {
        // TODO: 급여 계산
        return base + bonus;
    }
}

///  이거라도 하고 싶은 시간제: 급여 = 시간당 급여 × 근무시간
class PartTimeEmployee extends Employee {
    double hourly, hours;

    PartTimeEmployee(double hourly, double hours) {
        this.hourly = hourly;       // 시간당 급여
        this.hours = hours;         // 근무시간
    }

    @Override
    double calculateSalary() {
        // TODO: 급여 계산
        return hourly + hours;
    }
}

/**
 * [실행 예시]
 * 입력:
 * full 2000 500
 * 출력:
 * 2500
 *
 * 입력:
 * part 20 10
 * 출력:
 * 200
 * */

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 고용 형태 구분 : full 또는 part
        String type1 = sc.next();

        // 상위 타입 Employee
        Employee e;

        // 정규직이면 base, bonus 입력 후 FullTimeEmployee 생성
        if (type1.equals("full")) {
            double base = sc.nextDouble();
            double bonus = sc.nextDouble();
            e = new FullTimeEmployee(base, bonus);
        }
        // 시간제면 hourly, hours 입력 후 PartTimeEmployee 생성
        else {
            double hourly = sc.nextDouble();
            double hours = sc.nextDouble();
            e = new PartTimeEmployee(hourly, hours);
        }

        System.out.println(e.calculateSalary());
        sc.close();
    }
}