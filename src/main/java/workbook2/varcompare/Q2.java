package main.java.workbook2.varcompare;

import java.util.Scanner;

class Car {

    // [클래스 변수]
    // 전체 생성된 자동차 수 (공유)
    static int totalCars = 0;

    // [인스턴스 변수]
    // 이 자동차의 이름 (개별)
    String name;

    Car(String name) {
        this.name = name;
        // TODO: totalCars 증가

        // 새 차가 만들어질 때마다 공유 카운트 증가
        totalCars++;
    }
}

public class Q2 {       // Car (이름은 개별, 총 차량수는 공유)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String n1 = sc.next();
        String n2 = sc.next();
        String n3 = sc.next();

        Car c1 = new Car(n1);
        Car c2 = new Car(n2);
        Car c3 = new Car(n3);

        // totalCars는 클래스 변수로 인해서, 공유값. 따라서 3으로 동일하게 보임
        System.out.println(c1.name + " " + Car.totalCars);      // Hyundai 3
        System.out.println(c2.name + " " + Car.totalCars);      // Kia 3
        System.out.println(c3.name + " " + Car.totalCars);      // BMW 3

        // 스캐너 나오면 따라오는 끝맺기! 습관잡기
        sc.close();
    }
}
