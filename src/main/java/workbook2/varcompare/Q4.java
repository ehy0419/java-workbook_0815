package main.java.workbook2.varcompare;

import java.util.Scanner;

class Product {

    // [클래스 변수]
    // 전체 판매량 (모든 Product가 공유)
    static int totalSold = 0;

    // [인스턴스 변수]
    // 이 상품의 현재 재고
    int stock;

    Product(int stock) {
        this.stock = stock;
    }

    void sell(int quantity) {
        // TODO: stock 감소, totalSold 증가
        // 방어 로직
        // 판매수량이 0 이하이면 무시
        if (quantity <= 0) return;

        /**
         * 정적 메서드 Math 참고 사이트
         * https://developer.mozilla.org/ko/docs/Web/JavaScript/Reference/Global_Objects/Math/min
         */

        // 재고보다 많이 팔려고 하면 가능한 만큼만 판매
        // sell(int quantity)가 호출되면 요청 수량과 현재 재고 중 더 작은 값만큼만 실제로 판매하고
        // 그만큼 재고(stock)를 줄이고 총판매량(totalSold)을 늘립니다.
        int sellAmount = Math.min(quantity, stock); // 과판매 방지: 가능한 만큼만 판매

        // 인스턴스 상태 변경 : 재고 감소
        stock -= sellAmount;

        // 클래스 상태 변경 : 전체 판매량 증가(모든 Product가 공유)
        totalSold += sellAmount;
    }
}

public class Q4 {       // Product (총 판매량은 공유, 재고는 개별로)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int initialStock = sc.nextInt();
        Product p = new Product(initialStock);

        // 2 건의 판매 명령 로직
        for (int i = 0; i < 2; i++) {
            String cmd = sc.next();         // 판매만 'sell' 고려를 한 것을 가정 - 구매도 확장가능하면??
            int q = sc.nextInt();
            if (cmd.equals("sell")) {
                p.sell(q);
            }
        }

        // 재고(stock)와 총 판매량(total sold) 출력
        // TODO: p.stock과 Product.totalSold 출력
        System.out.println("Stock: " + p.stock + ", " + "Total Sold: " + p.totalSold);

        sc.close();
    }
}
