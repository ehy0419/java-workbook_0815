package main.java.workbook3.thissuper;

import java.util.Scanner;

class Box {
    // 필드
    int width, height, depth;

    // 기본 생성자
    Box() {
        // TODO: 매개변수 생성자 호출하여 1,1,1로 초기화
        this(1,1,1);
    }

    // 매개변수 생성자
    Box(int w, int h, int d) {
        // TODO: 멤버 초기화
        this.width = w;     // 매개변수 w를 현재 인스턴스의 width 필드에 대입
        this.height = h;    // 매개변수 h를 현재 인스턴스의 height 필드에 대입
        this.depth = d;     // 매개변수 d를 현재 인스턴스의 depth 필드에 대입
    }
}

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();   // 가로
        int h = sc.nextInt();   // 세로
        int d = sc.nextInt();   // 높이

        // 기본 생성자 사용
        Box b1 = new Box();

        // 매개변수 생성자 사용
        Box b2 = new Box(w, h, d);

        System.out.println(b1.width + " " + b1.height + " " + b1.depth);
        System.out.println(b2.width + " " + b2.height + " " + b2.depth);
        sc.close();
    }
}