package buoi1;

//encapsulation: đóng gói 
//inheritance: kế thừa

public class SinhVien extends Nguoi {
    private float GPA;

    // Default constructor
    public SinhVien() {
        super();
        System.out.println("Ham khoi tao lop con duoc goi");
    }

    // Constructor with parameters
    public SinhVien(String maSo, String hoTen, String ngaySinh, String diaChi, String gioiTinh, float GPA) {
        super(maSo, hoTen, ngaySinh, diaChi, gioiTinh);
        this.GPA = GPA;
    }

    public float getGPA() {
        return GPA;
    }

    public void setGPA(float GPA) {
        this.GPA = GPA;
    }

    @Override
    public void xinChao(int n) {
        System.out.println("hi?!");
    }

    // overloading
    public void quang(char c) {
        System.out.println("xư ly dau vao la char");
    }

    public void quang(int c) {
        System.out.println("xu ly dau vao la int");
    }

    protected void quang(String quang) {
        System.out.println("Java BE+Depops");
    }

    public String toString() { // nếu không có method này khi dùng lện hiển thị danh sách nó sẽ hiển thị
                               // toString mặc định của máy
        return "ma so : " + getmaSo() + ",ho ten: " + gethoTen() + ",Ngay sinh: " + getngaySinh() + ",Dia Chi: "
                + getdiaChi() + ",Gioi Tinh: " + getgioiTinh() + ",GPA: " + getGPA();

    }

}
