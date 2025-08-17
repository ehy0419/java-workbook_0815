package main.java.workbook2.methodcompare;

import java.util.Locale;
import java.util.Scanner;

/**
 * 참고 사이트
 * 링크단순화 : https://url.kr/hoidju
 * 출처: https://nack1400.tistory.com/ 알고리즘-자바-회문-문자열-체크-코딩테스트-String-문자열-문자열-뒤집기 [TIL로 프로 개발자 되기:티스토리]
 * */

class StringUtil {

    /**
     * 방식 1) 투 포인터(two-pointer)
     * - 문자열의 앞(i)과 뒤(j)에서 출발해 가운데로 오며 비교
     * - 대소문자 무시를 위해 미리 대문자로 통일(toUpperCase(Locale.ROOT))
     * - 시간복잡도 O(n)
     */
    static boolean isPalindromeTwoPointer(String s) {
        if (s == null) return false;            // 안전 처리
        s = s.toUpperCase(Locale.ROOT);         // 대소문자 구분 X
        int len = s.length();
        for (int i = 0; i < len / 2; i++) {     // 절반만 비교하면 충분
            if (s.charAt(i) != s.charAt(len - 1 - i)) {
                return false;                   // 하나라도 다르면 회문 아님
            }
        }
        return true;                            // 모두 같으면 회문
    }

    /**
     * 방식 2) StringBuilder.reverse()
     * - 문자열을 뒤집어서 원문과 같은지 비교
     * - equalsIgnoreCase로 대소문자 무시
     * - 시간복잡도 O(n)
     */
    static boolean isPalindromeReverse(String s) {
        if (s == null) return false;                                    // 안전 처리
        String reversed = new StringBuilder(s).reverse().toString();    // 뒤집기
        return s.equalsIgnoreCase(reversed);                            // 대소문자 구분 없이 비교
    }

    /**
     * (문제 원형) isPalindrome: 기본 해법으로 투 포인터를 사용
     * - 기존 Q4 스펙과 호환되도록 대표 메서드는 문제 원형 그대로.
     */
    static boolean isPalindrome(String s) {
        // TODO: 회문 여부 판단
        return isPalindromeTwoPointer(s);
    }

    // 출력 편의: true/false를 YES/NO로
    static String toYesNo(boolean b) {
        return b ? "YES" : "NO";
    }
}

public class Q4 {                               // StringUtil (회문 여부 판단, static만 사용)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();                 // 공백 없는 단어 입력 가정

        // 1) 투 포인터
        boolean twoPtr = StringUtil.isPalindromeTwoPointer(str);

        // 2) reverse
        boolean rev = StringUtil.isPalindromeReverse(str);

        // (문제 원형) 대표 메서드
        boolean basic = StringUtil.isPalindrome(str);

        // TODO: StringUtil.isPalindrome 호출 후 출력
        // 문제 요구(true/false) 출력 예
        System.out.println(twoPtr);     // 투 포인터
        System.out.println(rev);        // reverse
        System.out.println(basic);      // 기본 해법

        // 참고: YES/NO로 보고 싶다면
        System.out.println(StringUtil.toYesNo(twoPtr) + " " + StringUtil.toYesNo(rev));

        // ② 라벨 포함 형식(구분 쉬움) — 필요하면 아래 주석 해제해서 사용하세요.
        /*
        System.out.println("=== 회문 판별 결과 ===");
        System.out.println("[기본]        " + basic);
        System.out.println("[투 포인터]   " + twoPtr);
        System.out.println("[reverse]     " + rev);
        System.out.println("[요약 YES/NO] " + StringUtil.toYesNo(twoPtr) + " " + StringUtil.toYesNo(rev));
        */

        sc.close();
    }
}
