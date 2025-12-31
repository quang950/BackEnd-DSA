package buoi2;

import java.util.Scanner;

public class javaCore {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String name = "duong hao quang ";
        String mk= " 20/08/2006";
        String arr[] = name.split("\\s+");
        String res[] = mk.trim().split("/");
        for (String it : arr) {
            System.out.println(it);
        }     
        for (String matKhau : res){
            System.out.println(matKhau);
        }
    }
}