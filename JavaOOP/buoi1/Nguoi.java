package buoi1;
public class Nguoi {
    private String maSo;
    private String hoTen;
    private String ngaySinh;
    private String diaChi;
    private String gioiTinh;
//method
    public Nguoi(){
        System.out.println("Ham duoc khoi tao");
    }

    public Nguoi(String maSo, String hoTen, String ngaySinh , String diaChi ,String gioiTinh){
        this.maSo=maSo;
        this.hoTen=hoTen;
        this.ngaySinh=ngaySinh;
        this.diaChi=diaChi;
        this.gioiTinh=gioiTinh;
    }

    public void xinChao(int n){
        System.out.print("Xin chao!");
    }
    public void setmaSo(String maSo){
        this.maSo=maSo;
    }
    public String getmaSo(){
        return maSo;
    }

    public void sethoTen(String hoTen){
        this.hoTen=hoTen;
    }
    public String gethoTen(){
        return hoTen;
    }

    public void setngaySinh(String ngaySinh){
        this.ngaySinh = ngaySinh;
    }
    public String getngaySinh(){
        return ngaySinh;
    }

    public void setdiaChi(String diaChi){
        this.diaChi=diaChi;
    }
    public String getdiaChi(){
        return diaChi;
    }

    public void setgioiTinh(String gioiTinh){
        this.gioiTinh=gioiTinh;
    }
    public String getgioiTinh(){
        return gioiTinh;
    }

}
