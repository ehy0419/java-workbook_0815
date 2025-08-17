package main.java.workbook2.varcompare;

import java.util.Scanner;

/**
 * 주의 : 사용자가 메시지를 보낼 때마다 총 사용자 수와 개인 메시지 수를 관리하는 프로그램을 작성
 * 총 사용자 수 : totalUsers
 * 개인 메시지 수 : messagesSent
 * */

class ChatRoom {

    // [클래스 변수]
    // 채팅방에 참여한 전체 사용자 수 (공유)
    static int totalUsers = 0;

    // [인스턴스 변수]
    // 사용자 이름, 보낸 메시지 수(개별)
    String name;
    int messagesSent = 0;

    ChatRoom(String name) {
        this.name = name;

        // 새 사용자가 참여할 때마다 전체 유저 수 증가
        totalUsers++;
    }

    void sendMessages(int n) {
        // TODO: messagesSent와 ChatRoom.totalUsers 증가
        if (n <= 0) return;
        messagesSent += n;          // 개인 메시지 수만 증가(공유값 아님)
    }
}

public class Q6 {       // ChatRoom (전체 사용자 수는 공유, 메시지 수는 개별)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name1 = sc.next();
        int m1 = sc.nextInt();

        String name2 = sc.next();
        int m2 = sc.nextInt();

        ChatRoom u1 = new ChatRoom(name1);
        ChatRoom u2 = new ChatRoom(name2);

        u1.sendMessages(m1);
        u2.sendMessages(m2);

        // TODO: 각 사용자 이름과 messagesSent, ChatRoom.totalUsers 출력
        // 형식: 이름, 개인 메시지 수, 총 사용자 수
        System.out.println(u1.name + ", " + u1.messagesSent + ", " + u1.totalUsers);
        System.out.println(u2.name + ", " + u2.messagesSent + ", " + u2.totalUsers);

        sc.close();
    }
}
