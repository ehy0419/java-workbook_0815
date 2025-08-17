package main.java.workbook2.methodcompare;

import java.util.Scanner;

class Converter {
    // 화씨(F) → 섭씨(C) 변환 공식
    // `(F - 32) * 5/9`
    static double toCelsius(double f) {
        // TODO: 섭씨로 변환
        // 5/9 식에서 정수 나눗셈(결과 0)으로 나오니 유의!
        // 실수 5.0/9/0 식으로 실수 나눗셈으로 계산.
        return (f - 32) * 5.0/9.0;
    }

    // 섭씨(C) → 화씨(F) 변환 공식
    // `C * 9/5 + 32`
    double toFahrenheit(double c) {
        // TODO: 화씨로 변환
        return c * 9.0 / 5.0 + 32;
    }
}

public class Q3 {               // Converter (화씨 <-> 섭씨)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double f = sc.nextDouble();
        double c = sc.nextDouble();

        double cRes = Converter.toCelsius(f);       // static 호출
        Converter conv = new Converter();           // 인스턴스 객체 생성
        double fRes = conv.toFahrenheit(c);         // 인스턴스 메서드 호출

        // TODO: cRes와 fRes 출력
        System.out.println("섭씨(Celsius): " + cRes);
        System.out.println("화씨(Fahrenheit): " + fRes);
        sc.close();
    }
}
