package main.java.workbook3.polymorphism;

import java.util.Scanner;

/**
 * 문제 설명
 * 인터페이스 Playable과 이를 구현한 Piano, Guitar, Drum 클래스를 생성하고
 * Playable 배열을 통해 다형적으로 play()를 호출한다.
 * 각 클래스는 다른 메시지를 출력한다.
 * */

/**
 * 조건
 * 배열의 각 요소 타입은 인터페이스 Playable입니다.
 * */

// 연주 가능한 사물의 공통 인터페이스
interface Playable {
    void play();
}

// 구현체 Piano
class Piano implements Playable {
    @Override
    public void play() {
        System.out.println("Piano plays");
    }
}

// 구현체 Guitar - 기타 연습을 해볼까
class Guitar implements Playable {
    @Override
    public void play() {
        System.out.println("Guitar plays");
    }
}

// 구현체 Drum - 배우고 싶은 드럼~
class Drum implements Playable {
    @Override
    public void play() {
        System.out.println("Drum plays");
    }
}

/**
 * [실행 예시]
 * 입력:
 * piano drum guitar
 * 출력:
 * Piano plays
 * Drum plays
 * Guitar plays
 * */

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /**
         * [문제 발생]
         * 정상적으로 출력되지만 추가문과 같이 Null 문제 발생
         * piano drum guitar
         * Invalid input
         * Invalid input
         * Invalid input
         * <추가문>Exception in thread "main" java.lang.NullPointerException: Cannot invoke "main.java.workbook3.polymorphism.Playable.play()" because "instrument" is null
         *          * 	at main.java.workbook3.polymorphism.Q6.main(Q6.java:83)</추가문>
         * */

        // TODO: 배열의 크기가 3인 Playable 인터페이스 타입 배열을 선언, 변수명은 instruments
        Playable[] instruments = new Playable[3];

        // 입력을 순회하여 구현체 3 가지를 담는다!
        for (int i = 0; i < 3; i++) {
            String type = sc.next();
            // TODO: t 입력값이 "piano"인 경우 Piano 타입 객체, "guitar"인 경우 Guitar 타입 객체, "drum"인 경우 Drum 타입 객체를 instruments 배열에 추가합니다.
            switch (type) {
                case "Piano":
                    instruments[i] = new Piano();
                    break;
                case "Guitar":
                    instruments[i] = new Guitar();
                    break;
                case "Drum":
                    instruments[i] = new Drum();
                    break;
                default:
                    System.out.println("Invalid input");
            }
        }
        // TODO: instruments 배열에 추가된 객체들의 play() 메서드를 호출합니다.
        // 다형성
        for (Playable instrument : instruments) {
            instrument.play();    // 지역 변수 instrument
        }
        sc.close();
    }
}