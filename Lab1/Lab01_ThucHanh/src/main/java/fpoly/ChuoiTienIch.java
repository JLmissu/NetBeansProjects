package fpoly;

public class ChuoiTienIch {

    public String daoNguoc(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public boolean laDoiXung(String s) {
        String chuThuong = s.toLowerCase();
        return chuThuong.equals(daoNguoc(chuThuong));
    }

    public int demNguyenAm(String s) {
        int dem = 0;

        for (char c : s.toLowerCase().toCharArray()) {
            if ("aeiouy".indexOf(c) >= 0) {
                dem++;
            }
        }

        return dem;
    }
}