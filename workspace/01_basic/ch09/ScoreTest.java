package ch09;

public class ScoreTest {
    public static void main(String[] args) {
        int haruKor = 100;
        int haruEng = 90;
        int haruMath = 85;

        int namuKor = 90;
        int namuEng = 80;
        int namuMath = 75;

        //
        int haruSum = haruKor + haruEng + haruMath;
        double haruAvg = (haruSum / 3.0); // 평균
        // haruAvg = Math.round(haruAvg); // 평균(소수 첫째자리 반올림)
        haruAvg = Math.round(haruAvg * 10)/10.0; // 평균(소수 둘째자리 반올림)


        System.out.println("하루의 총점: " + haruSum);
        System.out.println("하루의 평균: " + haruAvg);

        int namuSum = namuEng + namuKor + namuMath;
        double namuAvg = Math.round(namuSum / 3.0);
        System.out.println("나무의 총점: " + namuSum);
        System.out.println("나무의 평균: " + namuAvg);

        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum / (3 * 2.0);
        System.out.println("전체 총점: " + totalSum);
        System.out.println("전체 평균: " + totalAvg);


    }
}
