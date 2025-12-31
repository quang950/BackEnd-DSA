package buoi1;

import java.util.Scanner;

import java.math.BigInteger;

public class JavaCore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "quang";
        String t = " duong";
        s = s.concat(t); // nối chuổi
        System.out.println(s);
        // contains là dạng trả về true fail
        String tenGoc = " Duong Hao Quang";
        String tenTim = "Quang";
        System.out.println("tenTim co trong tenGoc ?");
        System.out.println(tenGoc.contains(tenTim));

        // so sánh xâu ( String ) Dac biet ** equal()
        String a = "abcdfg";
        String b = "abcdfg";
        // giong nhau nên return true
        System.out.print("So sanh 2 mang: ");
        System.out.println(s.equals(t));
        // so sanh 2 xau , nếu = nhau return 0 , nếu sâu hiện tại nhỏ hơn sâu cần so
        // sánh thì return -1 , else return 1;
        System.out.println("So sanh xau: " + a.compareTo(b));

        String f = "asdasacasrarafa";
        for (char c : f.toCharArray()) { // toCharArray giúp biến String thành 1 mảng ký tự Array
            if (Character.isDigit(c)) {
                System.out.println(c);
            }
        }
        // chuyển dữ liệu từ xâu thành số
        String num = " 123412348";
        String Number = "123.5123";
        int n = Integer.parseInt(num.trim());
        float x = Float.parseFloat(Number);
        System.out.println(n);
        System.out.println(n + 1);

        // cộng trừ nhân chia số lớn
        BigInteger num1 = new BigInteger("12390129491294912931929412");
        BigInteger num2 = new BigInteger("12312312413524623423423414");
        System.out.println("Tong: "+num1.add(num2)); // cộng 2 số lớn 
        System.out.println("Tru: "+num1.subtract(num2)); // trừ 2 số lớn
        System.out.println("Nhan: "+num1.multiply(num2)); // nhân 2 số lớn 
        System.out.println("Nhan: "+num1.divide(num2));  // chia
        
 
    }
}
