package main.java.workbook3.inheritanceoverride;

class Animal {
    String name;                            // 모든 동물이 공통으로 가질 수 있는 이름
    void eat() {                            // 모든 동물이 공통으로 수행하는 동작
        System.out.println("Eating...");    // 요구 출력 형식
    }
}

class Dog extends Animal {                      // Dog는 Animal을 확장(extends)
    public Dog() {                              // 생성자 - Dog가 생성될 때
        super.name = "Dog";                     // super 키워드 맛보기 - super로 부모의 name 필드를 지정
    }

    void bark() {                               // Dog만의 동작
        System.out.println("Barking...");       // 요구 출력 형식
    }
}

public class Q1 {
    public static void main(String[] args) {
        Dog dog = new Dog();                    // 객체 생성 - Dog는 Animal의 name/eat를 물려받음
        System.out.println("dog.name = " + dog.name);
        dog.eat();                              // Animal의 eat()
        dog.bark();                             // Dog의 bark()
    }
}
