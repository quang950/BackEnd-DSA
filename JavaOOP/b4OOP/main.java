package b4OOP;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        sc.nextLine(); // để nó đọc enter tránh trô lệnh ( dư enter , enter sẽ đọc dưới maSo)
        List<SinhVien> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.println("SV"+i);
            String maSo = sc.nextLine();
            String hoTen = sc.nextLine();
            String lop = sc.nextLine();
            float GPA = sc.nextFloat(); 
            sc.nextLine();
            SinhVien sv = new SinhVien(maSo, hoTen, lop, GPA);
            list.add(sv);
            System.out.println("");
        }
        
        Collections.sort(list, new Comparator<SinhVien>() { // tra về giá trị gpa từ bé tới lớn
            @Override
            public int compare(SinhVien o1, SinhVien o2) {
            if (o1.getGPA() < o2.getGPA()) {
                return -1;
            } else if (o1.getGPA() > o2.getGPA()) {
                return 1;
            } else {
                if (o1.getmaSo().compareTo(o2.getmaSo()) > 0) {
                    return -1; // giu nguyen vi tri của o1 và o2
                } else {
                    return 1;
                }
            }
            }
        });

        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

    }
}
