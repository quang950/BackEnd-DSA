package buoi1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        method mt = new method();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("quan ly danh sach sinh vien : ");
            System.out.println("1.Them Sinh Vien ");
            System.out.println("2. Hien thi danh sach ");
            System.out.println("3.Sua thong tin sinh vien ");
            System.out.println("4.Xoa sinh vien ");
            System.out.println("0.Thoat");
            System.out.println(" Moi chon !");
            int chon = sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    System.out.print("ma so sinh vien :");
                    String ma = sc.nextLine();
                    System.out.print("Ho ten:");
                    String ten = sc.nextLine();
                    System.out.print("Ngay sinh Sinh vien:");
                    String birth = sc.nextLine();
                    System.out.print("Dia chi:");
                    String diachi = sc.nextLine();
                    System.out.print("gioi tinh:");
                    String gioitinh = sc.nextLine();
                    System.out.print("GPA: ");
                    float gpa = sc.nextFloat();
                    SinhVien sv = new SinhVien(ma, ten , birth , diachi, gioitinh,gpa);
                    mt.themSV(sv); 
                    break;  
                case 2: 
                    mt.hienThiDanhSach();
                    break;
                case 3:
                    System.out.println("Nhap ma so sinh vien can sua: ");
                    String maso = sc.nextLine();
                    System.out.println("Nhap ten moi:");
                    String Ten = sc.nextLine();
                    System.out.println("Nhap ngay sinh sinh vien: ");
                    String Ngay = sc.nextLine();
                    System.out.println("Dia chi: ");
                    String Diachi=sc.nextLine();
                    System.out.println("Gioi tinh: ");
                    String GioiTinh= sc.nextLine();
                    System.out.println("GPA");
                    float gPa =sc.nextFloat();
                    mt.suaSv(maso, Ten, Ngay, Diachi, GioiTinh, gPa);
                    break;
                case 4:
                case 0:
                    System.out.println("Tam Biet ! ");
                    return;
                default:
                    System.out.println("chon sai roi ! ");
            }
        }
    }
}
