package ch08;

public class WhileSalaryTest {
    public static void main(String[] args) {
        int month = 1; //근무달
        int salary =1; //월급

        while(salary < 1_0000_0000) {
            salary *= 2;
            month++;
        }

        System.out.println(month + "달의 월급: " + salary);
    }
}
