package b4OOP;

public class SinhVien extends nguoi {
        private  String maSo;
        private  String lop;
        private  float GPA;

        public SinhVien(String maSo , String hoTen , String lop ,String ngaySinh, float GPA){
            super(hoTen , ngaySinh);
            this.maSo = maSo;
            this.lop = lop;
            this.GPA = GPA;

        }

        public String getmaSo(){
            return maSo;
        }
        public void setmaSo(String maSo){
            this.maSo = maSo;
        }

        
        public String gethoTen(){
            return hoTen;
        }
        public void sethoTen(String hoTen){
            this.hoTen = hoTen;
        }

        
        public String getlop(){
            return lop;
        }
        public void setlop(String lop){
            this.lop = lop;
        }

        public String getngaySinh(){
            return ngaySinh;
        }
        public void setngaySinh(String ngaySinh){
            this.ngaySinh= ngaySinh;
        }

        
        public float getGPA(){
            return GPA;
        }
        public void setGPA(float GPA){
            this.GPA= GPA;
        }
         
        @Override
        public String toString(){
            return "Sinh Vien: "+maSo +" " + hoTen +" "+ lop+ " " + GPA ;
        }
        

}
