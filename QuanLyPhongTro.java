/**
 *
 * @author hoangvip85
 */
package com.mycompany.quanlyphongtro.controller;

import com.mycompany.quanlyphongtro.model.*;
import com.mycompany.quanlyphongtro.storage.FileController;
import java.util.*;
import java.util.stream.Collectors;

public class QuanLyPhongTro {
    private final Map<String, PhongTro> phongMap = new LinkedHashMap<>();
    private final Map<String, NguoiThue> nguoiByCccd = new LinkedHashMap<>();
    private final List<HoaDon> hoaDonList = new ArrayList<>();
    private final FileController file;

    public QuanLyPhongTro(){ this.file = new FileController(); loadAll(); }

    public void loadAll(){
        phongMap.clear(); nguoiByCccd.clear(); hoaDonList.clear();
        for(PhongTro p: file.loadPhong()) phongMap.put(p.getMa(), p);
        for(NguoiThue n: file.loadNguoi()) nguoiByCccd.put(n.getCccd(), n);
        hoaDonList.addAll(file.loadHoaDon());
    }
    public void saveAll(){
        file.savePhong(phongMap.values());
        file.saveNguoi(nguoiByCccd.values());
        file.saveHoaDon(hoaDonList);
    }

    // PHONG
    public boolean addPhong(PhongTro p){ if(phongMap.containsKey(p.getMa())) return false; phongMap.put(p.getMa(),p); return true; }
    public boolean updatePhong(PhongTro p){ if(!phongMap.containsKey(p.getMa())) return false; phongMap.put(p.getMa(),p); return true; }
    public boolean removePhong(String ma){
        return phongMap.remove(ma)!=null;
    }
    public List<PhongTro> searchPhong(String keyword){
        String k=keyword.toLowerCase();
        return phongMap.values().stream().filter(x -> x.getMa().toLowerCase().contains(k) || x.getTinhTrang().toLowerCase().contains(k)).collect(Collectors.toList());
    }
    public List<PhongTro> listPhong(){ return new ArrayList<>(phongMap.values()); }

    // NGUOI THUE
    public boolean addNguoi(NguoiThue n){ if(nguoiByCccd.containsKey(n.getCccd())) return false; nguoiByCccd.put(n.getCccd(),n); return true; }
    public boolean updateNguoi(NguoiThue n){ if(!nguoiByCccd.containsKey(n.getCccd())) return false; nguoiByCccd.put(n.getCccd(),n); return true; }
    public boolean removeNguoi(String cccd){ return nguoiByCccd.remove(cccd)!=null; }
    public List<NguoiThue> searchNguoi(String keyword){
        String k=keyword.toLowerCase();
        return nguoiByCccd.values().stream().filter(x -> x.getHoTen().toLowerCase().contains(k) || x.getCccd().toLowerCase().contains(k) || x.getMaPhong().toLowerCase().contains(k)).collect(Collectors.toList());
    }
    public List<NguoiThue> listNguoi(){ return new ArrayList<>(nguoiByCccd.values()); }

    // HOA DON
    public void addOrUpdateHoaDon(HoaDon hd){
        for(int i=0;i<hoaDonList.size();i++){
            HoaDon x=hoaDonList.get(i);
            if(x.getMaPhong().equals(hd.getMaPhong()) && x.getThang()==hd.getThang() && x.getNam()==hd.getNam()){
                hoaDonList.set(i, hd); return;
            }
        }
        hoaDonList.add(hd);
    }
    public boolean removeHoaDon(String maPhong, int thang, int nam){
        return hoaDonList.removeIf(x -> x.getMaPhong().equals(maPhong) && x.getThang()==thang && x.getNam()==nam);
    }
    public List<HoaDon> searchHoaDon(String keyword){
        String k=keyword.toLowerCase();
        return hoaDonList.stream().filter(x -> (x.getMaPhong()+" "+x.getThang()+"/"+x.getNam()).toLowerCase().contains(k)).collect(Collectors.toList());
    }
    public List<HoaDon> listHoaDon(){ return new ArrayList<>(hoaDonList); }
}
