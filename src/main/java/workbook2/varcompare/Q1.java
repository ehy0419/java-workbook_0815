package main.java.workbook2.varcompare;

class Counter {

    ///  클래스 변수
    // [클래스 변수] 모든 객체가 '공유'하는 누적 카운트
    static int count = 0;

    ///  인스턴스 변수
    // [인스턴스 변수] 각 객체만의 고유 번호
    int id;

    Counter() {
        // TODO: count 증가 후 id에 할당
        // 1) 새 객체가 만들어질 때마다 공유 카운트 증가
        count++;
        // 2) 증가된 값을 이 객체의 고유 id로 사용
//        id = count++;       // 1 1
                            // 3 4
        id = count;         // 1 1
                            // 2 2
    }
}

public class Q1 {       // Counter (static 카운터 + 개별 id)
    public static void main(String[] args) {

        Counter c1 = new Counter();     // new 키워드로 Counter 라는 생성자로 객체1 생성 - Counter 변수 c1 생성
        System.out.println(c1.id + " " + Counter.count);    // 결과값 : 1 1

        Counter c2 = new Counter();     // new 키워드로 Counter 라는 생성자로 객체2 생성 - Counter 변수 c2 생성
        System.out.println(c2.id + " " + Counter.count);    // 결과값 : 2 2
    }
}
