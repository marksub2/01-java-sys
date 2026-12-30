package ch08;

public class ForSalaryTest {
    public static void main(String[] args) {
        long salary = 1; //월급

        for(int month = 1; month < 36; month++){
            System.out.println(month + "개월 차 급여: " + salary);
            salary *= 2;

        }
        System.out.println("3년째 급여: " + salary);
    }
}
