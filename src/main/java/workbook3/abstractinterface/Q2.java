package main.java.workbook3.abstractinterface;

import java.util.Scanner;

/// 문제 설명
/// Playable 인터페이스를 정의하여 play() 메서드를 선언하고
/// Piano와 Guitar 클래스가 이를 구현하도록 한다.
/// main에서 악기 종류를 입력받아 play()를 호출한다.

/// 인터페이스: 모든 메서드는 자동으로 public abstract, 필드는 public static final
interface Playable {
    void play(); // 인터페이스의 모든 메서드는 public abstract가 자동 부여됨
}

// 인터페이스의 구현 시, 메서드는 public
class Piano implements Playable {
    @Override
    public void play() {
        // TODO: "Piano plays" 출력
        System.out.println("Piano plays");
    }
}

class Guitar implements Playable {
    @Override
    public void play() {
        // TODO: "Guitar plays" 출력
        System.out.println("Guitar plays");
    }
}

/**
 *
 * [실행 예시]
 * 입력:
 * piano guitar
 *
 * 출력:
 * Piano plays
 * Guitar plays
 * */

/// 생각해보면 좋은 것?
/// 인터페이스 메서드의 public 규칙
/// 다형성
/// SOLID 원칙 중 의존관계 역전 원칙

/**
 * 의존관계 역전 원칙
 * 객체 지향 프로그래밍에서 의존관계 역전 원칙은 소프트웨어 모듈들을 분리하는 특정 형식을 지칭한다.
 * 이 원칙을 따르면, 상위 계층(정책 결정)이 하위 계층(세부 사항)에 의존하는
 * 전통적인 의존관계를 반전(역전)시킴으로써 상위 계층이 하위 계층의 구현으로부터 독립되게 할 수 있다.
 * 이 원칙은 다음과 같은 내용을 담고 있다.
 *
 * 첫째, 상위 모듈은 하위 모듈에 의존해서는 안된다. 상위 모듈과 하위 모듈 모두 추상화에 의존해야 한다.
 * 둘째, 추상화는 세부 사항에 의존해서는 안된다. 세부사항이 추상화에 의존해야 한다.
 *
 * 이 원칙은 '상위와 하위 객체 모두가 동일한 추상화에 의존해야 한다'는 객체 지향적 설계의 대원칙을 제공한다.
 * */

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String i1 = sc.next();
        String i2 = sc.next();

        // 삼항 연산자로 인터페이스 타입 참조에 실제 구현체를 할당해준다.
        Playable inst1 = i1.equals("piano") ? new Piano() : new Guitar();
        Playable inst2 = i2.equals("piano") ? new Piano() : new Guitar();

        // 다형성 : 동일한 인터페이스 타입에서 다른 구현체가 동작된다.
        inst1.play();
        inst2.play();

        sc.close();
    }
}
