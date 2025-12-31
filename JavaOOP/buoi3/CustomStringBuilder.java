package buoi3;

import java.util.Scanner;

public class CustomStringBuilder {
    public static void convert(StringBuilder sb){
        for (int i = 0 ; i < sb.length() ; i++){
            sb.replace(i, i+1, Character.toLowerCase(sb.charAt(i))+ ""); // hàm đổi in hoa thành chử thường là toLowerCase ( là method của character)
        }// dùng thêm sb.replace ở đầu là vì nó là hàm của StringBuilder , không có nó không dùng được trong StringBuilder
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("abc "); // nó thay đổi trực tiếp trên xâu ban đầu(tính chất mutable)(thay
                                                      // vì String có tính bất biến , không thay đổi ở sâu ban đầu được
                                                      // )

        sb.append("QUANG "); // nối devon vào sau abc
        sb.insert(4, "hello "); // hàm chèn vào 1 vị trí bất kì (4 là vị trí muốn chèn , trong " " là nội dung)
        System.out.println(sb);

        sb.delete(0, 4); // xóa -> hello Quang
        System.out.println(sb);

        sb.replace(0, 5, "DEVON CHAO"); // hàm thay thế nội dung trong đoạn cần sửa đó thành 1 nội dung khác -> Devon
                                        // chao Quang
        System.out.println(sb);

        // sb.reverse(); // hàm đảo ngược lại nội dung của sb ->gnauQ oahc noveD

        sb.deleteCharAt(sb.length()-1); // xóa kí tự cuối cùng của sb
        System.out.println(sb);

        sb.isEmpty(); // kiểm tra rỗng

        StringBuffer sf = new StringBuffer(); // y chang StringBuilder nhưng không cho access đa luồng

        
        // result hiện đang là DEVON CHAO QUAN
        // vậy chuyển sâu từ in hoa -> thường như nào ? (tạo hàm convert)
    }
}
