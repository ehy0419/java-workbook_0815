package main.java.workbook3.accesslevel;

import java.util.Scanner;

class LibraryBook {

    ///  직접 접근 금지
    private String title;
    private String author;

    ///  생성자 - 생성 할 때만 값 설정
    LibraryBook(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // 읽기 전용 getTitle()
    // TODO: title getter
    public String getTitle() {
        return this.title;
    }
    // 읽기 전용 getAuthor()
    // TODO: author getter
    public String getAuthor() {
        return this.author;
    }
}

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryBook[] books = new LibraryBook[3];       // 책 3권 배열 준비

        for (int i = 0; i < 3; i++) {                   // 책 3권 반복 입력
            String t = sc.next();                       // 책 제목
            String a = sc.next();                       // 책 저자

            books[i] = new LibraryBook(t, a);           // 생성자 통해 필드 설정(읽기 전용)
        }

        // TODO: 등록한 모든 도서들의 title, author를 출력
        for (int i = 0; i < 3; i++) {                   // 모든 도서 출력
            System.out.println(books[i].getTitle() + " " + books[i].getAuthor());
        }

        sc.close();
    }
}
