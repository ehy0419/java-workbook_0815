package main.java.workbook3.accesslevel;

import java.util.Scanner;

class SecureFile {
    private String fileName;                                    // 파일이름은 은닉

    ///  생성자
    SecureFile(String fileName) {                               // 생성자에서 파일명 설정
        this.fileName = fileName;
    }

    // 열람 권한 메서드
    public void read(boolean hasPermission) {
        // TODO: 권한이 있으면 파일 이름 출력, 없으면 "권한 없음" 출력
        if (hasPermission) {                                    // 권한 있으면 파일 읽기 허용
            System.out.println("Reading file " + fileName);
        } else {
            System.out.println("Permission denied");            // 권한 없으면 거절 메시지
        }
    }
}

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);                    // 입력 : secret.txt granted denied
        String file = sc.next();                                // 파일 이름
        String p1 = sc.next();                                  // 열람 권한 유
        String p2 = sc.next();                                  // 열람 권한 무

        ///  기밀문서 생성
        SecureFile sf = new SecureFile(file);                   // 파일 이름은 은닉
        sf.read(p1.equals("granted"));                          // granted 이면 true
        sf.read(p2.equals("granted"));                          // 아니면 false

        sc.close();
    }
}