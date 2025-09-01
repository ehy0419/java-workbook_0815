package main.java.workbook3.thissuper;

import java.util.Scanner;

///  부모
class Vehicle {
    String model;           // 모델명
    int year;               // 차량 연식

    Vehicle(String model, int year) {
        this.model = model;     // 현재 인스턴스의 model 초기화
        this.year = year;       // 현재 인스턴스의 year  초기화
    }

    ///  문자열... toString
    public String toString() {
        return "Model: " + model + ", Year: " + year;
    }
}

/// 자식 - 주입 연료 정보 추가
class Car extends Vehicle/* TODO: Vehicle 클래스 상속 */ {
    String fuel;                    // 연료

    Car(String model, int year, String fuel) {
        // TODO: super() 호출 및 fuel 초기화
        super(model, year);         // 부모의 필드부터 초기화
        this.fuel = fuel;           // 자식 필드 초기화
    }

    // 부모의 문자열 재사용
    @Override
    public String toString() {
        // TODO: super 키워드 활용해서 Model, Year 정보와 함께 Fuel: " + fuel 출력
        return super.toString() + ", Fuel: " + fuel;
    }
}

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 부모
        String model = sc.next();
        int year = sc.nextInt();

        // 자식
        String fuel = sc.next();

        // Car 객체 생성
        Car car = new Car(model, year, fuel);
        System.out.println(car.toString());

        sc.close();
    }
}
