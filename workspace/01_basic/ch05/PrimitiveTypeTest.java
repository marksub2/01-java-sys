package ch05;

public class PrimitiveTypeTest {
    public static void main(String[] args){ //메인 메소드
        int stalin = 4;
        int guy = 21241241;
        float boy =12312341F;

        int score = 100;
        System.out.println(score);

        byte b = 127;
        System.out.println(b);

        short s = 10000;
        System.out.println(s);

        int num = 1000000000;
        System.out.println(num);

        long bigNum = 10000000000L;
        System.out.println(bigNum);

        double pi = 3.1415926535;
        System.out.println(pi);
        //반지름이 5인 원의 넓이를 계산해서 출력
        System.out.println(5 * 5 * pi);
        //반지름이 4인 원의 넓이를 계산해서 출력
        System.out.println(4 * 4 * pi);

        float shortPi = 3.14F;
        System.out.println(shortPi);

        boolean isGood = true;
        System.out.println(isGood);

        boolean isMan = false;
        System.out.println(isMan);

        char grade = 'A';
        System.out.println(grade);

        //문자열 : 2글자 이상의 문자들을 저장
        //String type 변수로 ""를 사용한다.


        String firstName = "멋쟁이";
        String lastName = "사자처럼";
        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(firstName + " " + lastName);

        //final : 상수 선언
        final double PI = 3.1415926535;
        //반지름이 5인 원의 넓이를 계산해서 출력
        System.out.println(5 * 5 * PI);
        //반지름이 4인 원의 넓이를 계산해서 출력
//        PI = 3.14; //상수는 재할당 불가
        System.out.println(4 * 4 * PI);
    }
}
