package buoi1;
import java.util.ArrayList;


public class method {
    private ArrayList<SinhVien> danhSach = new ArrayList<>();
    // CRUD 
    public void themSV(SinhVien sv){
        danhSach.add(sv);
    }
    
    public void hienThiDanhSach(){
        if(danhSach.isEmpty()){
            System.out.println("Khong co sinh vien nao !");
        }else{
            for(SinhVien sv : danhSach){
                System.out.println(sv);
            }
        }
    }
    
    public void suaSv(String maso , String tenMoi ,String ngaySinhMoi,String diaChimoi ,String GioiTinhMoi, float GPQmoi){
        for(SinhVien sv : danhSach){
            if (sv.getmaSo().equals(maso)){
                sv.sethoTen(tenMoi);
                sv.setngaySinh(ngaySinhMoi);
                sv.setdiaChi(diaChimoi);
                sv.setgioiTinh(GioiTinhMoi);
                sv.setGPA(GPQmoi);
            }
        }
    }
}
