public class code {
    static class hinhChuNhat {
        private int CD;
        private int CR;

        int getThamSo() {
            return CD * CR;
        }

        void setThamSo(int CD, int CR) {
            this.CD = CD;
            this.CR = CR;
        }
    }

    public class Main {
        public static void main(String[] args) {
            hinhChuNhat HCN = new hinhChuNhat();
            HCN.setThamSo(5, 10);
            int DapSo = HCN.getThamSo();
            System.out.println(DapSo);
        }
    }

}
