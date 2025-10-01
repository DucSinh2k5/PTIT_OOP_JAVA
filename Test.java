package model2;

public class Test{
    public static void main(String[] args) {
        double degree = 60;  // góc 60 độ
        double radian = Math.toRadians(degree);

        double sinVal = Math.sin(radian);
        double cosVal = Math.cos(radian);

        System.out.println("sin(60°) = " + sinVal);
        System.out.println("cos(60°) = " + cosVal);
    }
}
