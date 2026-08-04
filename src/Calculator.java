import java.util.Scanner;

public class Calculator {
    private Integer num1;
    private Integer num2;
    private String operator;


    public Calculator(Integer num1, Integer num2, String operator) {
        this.num1 = num1;
        this.num2 = num2;
        this.operator = operator;
    }

    public void setNum1(Integer num1) {
        this.num1 = num1;
    }

    public void setNum2(Integer num2) {
        this.num2 = num2;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public Integer getNum1() {
        return num1;
    }

    public Integer getNum2() {
        return num2;
    }

    public String getOperator() {
        return operator;
    }
//    boolean validationforSingularity(Integer num2){
//        if(num2 != 0){
//            return false;
//        }return true;
//
//    }
}
