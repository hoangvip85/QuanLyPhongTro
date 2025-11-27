/**
 *
 * @author hoangvip85
 */
package com.mycompany.quanlyphongtro.model;

public class NguoiThue {
    private String hoTen;
    private String cccd;
    private String sdt;
    private String ngayVaoO; // yyyy-MM-dd
    private String maPhong;  // lien ket PhongTro.ma

    public NguoiThue() {}

    public NguoiThue(String hoTen, String cccd, String sdt, String ngayVaoO, String maPhong) {
        this.hoTen = hoTen; this.cccd = cccd; this.sdt = sdt; this.ngayVaoO = ngayVaoO; this.maPhong = maPhong;
    }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getCccd() { return cccd; }
    public void setCccd(String cccd) { this.cccd = cccd; }
    public String getSdt() { return sdt; }
    public void setSdt(String sdt) { this.sdt = sdt; }
    public String getNgayVaoO() { return ngayVaoO; }
    public void setNgayVaoO(String ngayVaoO) { this.ngayVaoO = ngayVaoO; }
    public String getMaPhong() { return maPhong; }
    public void setMaPhong(String maPhong) { this.maPhong = maPhong; }

    public String toCSV(){
        return CSV.escape(hoTen)+","+CSV.escape(cccd)+","+CSV.escape(sdt)+","+CSV.escape(ngayVaoO)+","+CSV.escape(maPhong);
    }
    public static NguoiThue fromCSV(String line){
        String[] p = CSV.split(line,5);
        return new NguoiThue(CSV.unescape(p[0]), CSV.unescape(p[1]), CSV.unescape(p[2]), CSV.unescape(p[3]), CSV.unescape(p[4]));
    }
}
