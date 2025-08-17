package main.java.workbook2.methodcompare;

import java.util.Scanner;

class Vector2D {
    /**
     * 조건
     * 거리 계산은 Math.hypot을 사용할 수 있습니다.
     */

    double x;
    double y;

    Vector2D(double x, double y) {
        // this.x / this.y : 현재 객체의 필드를 가리키는 키워드
        this.x = x;
        this.y = y;
    }

    // 클래스 메서드: 두 벡터 객체를 받아 거리 계산(상태 없음 → static 적합)
    static double distance(Vector2D a, Vector2D b) {
        // TODO: 두 벡터 사이 거리 반환
        // Math.hypot(dx, dy) = sqrt(dx*dx + dy*dy) 안정적 계산
        return Math.hypot(a.x - b.x, a.y - b.y);
    }

    /**
     * Math.hypot 에서 sqrt 뜻
     * Math.hypot 에서 sqrt는 제곱근(square root)을 의미합니다.
     * `Math.hypot(x, y)`는 피타고라스 정리를 이용하여 빗변의 길이를 계산하는데,
     * 이때 sqrt는 x의 제곱과 y의 제곱의 합에 대한 제곱근을 구하는 역할을 합니다.
     * 즉, sqrt(x*x + y*y) 와 동일한 계산을 수행합니다.
     *
     * 설명
     * sqrt (제곱근):
     * 어떤 수를 제곱했을 때 원래 수가 되는 수를 찾는 연산입니다.
     * 예를 들어, 4의 제곱근은 2입니다. (2 * 2 = 4)
     *
     * Math.hypot(x, y):
     * 직각삼각형의 두 변의 길이 x와 y가 주어졌을 때, 빗변의 길이를 계산하는 함수입니다.
     * 피타고라스 정리에 따르면 빗변의 제곱은 두 변의 제곱의 합과 같으므로,
     * `Math.hypot(x, y)`는 sqrt(x*x + y*y) 와 동일한 결과를 반환합니다.
     *
     * 예시:
     * Math.hypot(3, 4) 는 sqrt(3*3 + 4*4) 와 같고,
     * 이는 sqrt(9 + 16) 즉 sqrt(25) 이므로 5를 반환합니다.
     * */

    // 인스턴스 메서드: 현재 벡터(this)에 다른 벡터를 더해 상태 변경
    void add(Vector2D other) {
        // TODO: 현재 벡터에 other를 더함
        this.x += other.x;
        this.y += other.y;
    }
}

public class Q6 {                                   // Vector2D (거리/벡터 덧셈)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        Vector2D v1 = new Vector2D(x1, y1);
        Vector2D v2 = new Vector2D(x2, y2);

        // 거리 계산
        double dist = Vector2D.distance(v1, v2);

        // v1 = v1 + v2
        v1.add(v2);
        // TODO: dist와 v1.x, v1.y 출력

        // 예시 출력은 "2.8284271247461903 4 6"
        // v1.x, v1.y가 정수로 떨어지는 케이스이므로 캐스팅해 예시를 맞춤
        System.out.println(dist + " " + (int) v1.x + " " + (int) v1.y);
        sc.close();
    }
}
