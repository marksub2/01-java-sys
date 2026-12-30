package ch08;

public class ForSolve {
    public static void main(String[] args) {
        // 1~100 합계
        int sum1 = 0;
        for(int i = 1; i<=100; i++){
            sum1 += i;
        }
        System.out.println(sum1);
        // 1~100 홀수 합계
        int sum12 = 0;
        for(int i = 1; i<=100; i +=2 ){
            sum12 += i;
        }
        System.out.println(sum12);
        // 1~100 짝수 합계
        int sum123 = 0;
        for(int i = 0; i<=100; i +=2 ){
            sum123 += i;
        }
        System.out.println(sum123);

    }
}
