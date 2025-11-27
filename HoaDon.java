/**
 *
 * @author hoangvip85
 */
package com.mycompany.quanlyphongtro.model;

public class HoaDon {
    private String maPhong;
    private int thang;    
    private int nam;       
    private double tienPhong;
    private double dien;
    private double nuoc;

    public HoaDon() {}
    public HoaDon(String maPhong, int thang, int nam, double tienPhong, double dien, double nuoc){
        this.maPhong = maPhong; this.thang = thang; this.nam = nam; this.tienPhong = tienPhong; this.dien = dien; this.nuoc = nuoc;
    }

    public String getMaPhong(){return maPhong;}    public void setMaPhong(String v){maPhong=v;}
    public int getThang(){return thang;}           public void setThang(int v){thang=v;}
    public int getNam(){return nam;}               public void setNam(int v){nam=v;}
    public double getTienPhong(){return tienPhong;}public void setTienPhong(double v){tienPhong=v;}
    public double getDien(){return dien;}          public void setDien(double v){dien=v;}
    public double getNuoc(){return nuoc;}          public void setNuoc(double v){nuoc=v;}

    public double tong(){ return tienPhong + dien + nuoc; }

    public String toCSV(){
        return CSV.escape(maPhong)+","+thang+","+nam+","+tienPhong+","+dien+","+nuoc;
    }
    public static HoaDon fromCSV(String line){
        String[] p = CSV.split(line,6);
        return new HoaDon(CSV.unescape(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]), Double.parseDouble(p[3]), Double.parseDouble(p[4]), Double.parseDouble(p[5]));
    }
}
