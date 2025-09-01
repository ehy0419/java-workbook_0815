package main.java.workbook3.inheritanceoverride;

import java.util.Scanner;

class Vehicle {                                     // 일반적인 이동
    void move() {
        System.out.println("Vehicle is moving");
    }
}

class Car extends Vehicle {
    @Override
    void move() {
        // TODO: "Car is moving" 출력
        System.out.println("Car is moving");
        // 자동차에 알맞는 메시지
    }
}

class Bike extends Vehicle {
    @Override
    void move() {
        // TODO: "Bike is moving" 출력
        System.out.println("Bike is moving");
        // 자전거에 알맞는 메시지
    }
}

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        // 입력 : car bike car
        Vehicle[] vehicles = new Vehicle[3];        // 부모 배열

        for (int i = 0; i < 3; i++) {
            String type = sc.next();                // car bike car
            vehicles[i] = type.equals("car")        // car와 같으면?
                    ? new Car()                     // 조건식 맞으면 Car
                    : new Bike();                   // 조건식 아니면 Bike
        }

        for (Vehicle v : vehicles) {                // 반복~
            v.move();                               // move() 메서드 실행
        }

        sc.close();
    }
}