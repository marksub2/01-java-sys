package ch07;

public class SwitchDiscountTest {

    /*
        회원 등급에 따른 할인 혜택을 적용하는 예제
        A - 골드 50%
        B - 실버 30%
        C - 브론즈 10%
        D - 일반 0%
     */
    public static void main(String[] args){
        int price = 10000;
        char grade = 'C';
        int discountRate = 0;
        int lastPrice = price;

        //if만사용
        if (grade == 'A'){
            discountRate = 50;
        } else if (grade == 'B') {
            discountRate = 30;
        } else if (grade == 'C') {
            discountRate = 10;

        }

        //switch
        switch(grade){
            case 'A':
                discountRate = 50;
                break;
            case 'B':
                discountRate = 30;
                break;
            case 'C':
                discountRate = 10;
                break;
        }

        lastPrice = (int)(price * (1 - discountRate/100.0));

        System.out.printf("회원님은 %s등급이므로 정상가 %d원에서 %d%% 할인된 가격 %d원 입니다.", grade, price, discountRate, lastPrice);
    }
}
