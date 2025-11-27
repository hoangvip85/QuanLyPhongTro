/**
 *
 * @author hoangvip85
 */
package com.mycompany.quanlyphongtro.model;

import java.util.Objects;

public class PhongTro {
    private String ma;       
    private double gia;     
    private double dienTich; 
    private String tinhTrang;

    public PhongTro() {}

    public PhongTro(String ma, double gia, double dienTich, String tinhTrang) {
        this.ma = ma; this.gia = gia; this.dienTich = dienTich; this.tinhTrang = tinhTrang;
    }

    public String getMa() { return ma; }
    public void setMa(String ma) { this.ma = ma; }
    public double getGia() { return gia; }
    public void setGia(double gia) { this.gia = gia; }
    public double getDienTich() { return dienTich; }
    public void setDienTich(double dienTich) { this.dienTich = dienTich; }
    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }

    public String toCSV() {
        return escape(ma)+","+gia+","+dienTich+","+escape(tinhTrang);
    }
    public static PhongTro fromCSV(String line) {
        String[] p = CSV.split(line, 4);
        return new PhongTro(CSV.unescape(p[0]), Double.parseDouble(p[1]), Double.parseDouble(p[2]), CSV.unescape(p[3]));
    }

    private static String escape(String s){return CSV.escape(s);}    

    @Override public boolean equals(Object o){
        if(this==o) return true; if(!(o instanceof PhongTro)) return false; PhongTro x=(PhongTro)o; return Objects.equals(ma,x.ma);
    }
    @Override public int hashCode(){return Objects.hash(ma);}    
}
