/**
 *
 * @author hoangvip85
 */
package com.mycompany.quanlyphongtro;

import com.mycompany.quanlyphongtro.controller.QuanLyPhongTro;
import com.mycompany.quanlyphongtro.model.*;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.RowFilter;

public class MainFrame extends JFrame {
    private final QuanLyPhongTro ql = new QuanLyPhongTro();

    private JTabbedPane tabs;

    // PHONG
    private JTextField tfP_Ma, tfP_Gia, tfP_DienTich, tfP_TinhTrang, tfP_Search;
    private JTable tbPhong; private DefaultTableModel mdlPhong;

    // NGUOI
    private JTextField tfN_Ten, tfN_CCCD, tfN_SDT, tfN_Ngay, tfN_MaPhong, tfN_Search;
    private JTable tbNguoi; private DefaultTableModel mdlNguoi;

    // HOA DON
    private JTextField tfH_MaPhong, tfH_Thang, tfH_Nam, tfH_TienPhong, tfH_Dien, tfH_Nuoc, tfH_Search;
    private JTable tbHoaDon; private DefaultTableModel mdlHoaDon;

    public MainFrame(){
        setTitle("Quản Lý Phòng Trọ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 640);
        setLocationRelativeTo(null);
        buildUI();
        reloadAll();
    }

    private void buildUI(){
        tabs = new JTabbedPane();
        tabs.add("Phòng", buildPhongPanel());
        tabs.add("Người thuê", buildNguoiPanel());
        tabs.add("Hoá đơn", buildHoaDonPanel());

        JButton btnSaveAll = new JButton("Lưu tất cả");
        btnSaveAll.addActionListener(e -> { ql.saveAll(); JOptionPane.showMessageDialog(this, "Đã lưu vào mục data/"); });

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(btnSaveAll);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(tabs, BorderLayout.CENTER);
        getContentPane().add(bottom, BorderLayout.SOUTH);
    }

    private JPanel buildPhongPanel(){
        JPanel p = new JPanel(new BorderLayout(8,8));

        JPanel form = new JPanel(new GridLayout(2,5,8,8));
        tfP_Ma=new JTextField(); tfP_Gia=new JTextField(); tfP_DienTich=new JTextField(); tfP_TinhTrang=new JTextField(); tfP_Search=new JTextField();
        form.add(labeled("Mã phòng", tfP_Ma));
        form.add(labeled("Gía (VND)", tfP_Gia));
        form.add(labeled("Diện tích (m2)", tfP_DienTich));
        form.add(labeled("Tình trạng", tfP_TinhTrang));
        form.add(labeled("Tìm nhanh", tfP_Search));

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton bAdd=new JButton("Thêm"); bAdd.addActionListener(e->addPhong());
        JButton bUpd=new JButton("Sửa"); bUpd.addActionListener(e->updatePhong());
        JButton bDel=new JButton("Xoá"); bDel.addActionListener(e->delPhong());
        JButton bReload=new JButton("Tải lại"); bReload.addActionListener(e->reloadPhong());
        btns.add(bAdd); btns.add(bUpd); btns.add(bDel); btns.add(bReload);

        mdlPhong = new DefaultTableModel(new Object[]{"Mã phòng","Giá","Diện tích","Tình trạng"},0){
            @Override public boolean isCellEditable(int r,int c){return false;}
        };
        tbPhong = new JTable(mdlPhong);
        tbPhong.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tbPhong.getSelectionModel().addListSelectionListener(e->{
            int r=tbPhong.getSelectedRow(); if(r>=0){
                int m=tbPhong.convertRowIndexToModel(r);
                tfP_Ma.setText(mdlPhong.getValueAt(m,0).toString());
                tfP_Gia.setText(mdlPhong.getValueAt(m,1).toString());
                tfP_DienTich.setText(mdlPhong.getValueAt(m,2).toString());
                tfP_TinhTrang.setText(mdlPhong.getValueAt(m,3).toString());
            }
        });
        TableRowSorter<DefaultTableModel> sorter=new TableRowSorter<>(mdlPhong); tbPhong.setRowSorter(sorter);
        tfP_Search.getDocument().addDocumentListener((SimpleDocListener) e->{
            String k=tfP_Search.getText(); sorter.setRowFilter(k.isBlank()?null:RowFilter.regexFilter("(?i)"+PatternUtil.escapeRegex(k))); });

        p.add(form, BorderLayout.NORTH);
        p.add(new JScrollPane(tbPhong), BorderLayout.CENTER);
        p.add(btns, BorderLayout.SOUTH);
        return p;
    }

    private JPanel buildNguoiPanel(){
        JPanel p = new JPanel(new BorderLayout(8,8));
        JPanel form = new JPanel(new GridLayout(2,6,8,8));
        tfN_Ten=new JTextField(); tfN_CCCD=new JTextField(); tfN_SDT=new JTextField(); tfN_Ngay=new JTextField(); tfN_MaPhong=new JTextField(); tfN_Search=new JTextField();
        form.add(labeled("Họ tên", tfN_Ten));
        form.add(labeled("CCCD", tfN_CCCD));
        form.add(labeled("SDT", tfN_SDT));
        form.add(labeled("Ngày vào ở (dd/mm/yyyy)", tfN_Ngay));
        form.add(labeled("Mã phòng", tfN_MaPhong));
        form.add(labeled("Tìm nhanh", tfN_Search));

        JPanel btns=new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton bAdd=new JButton("Thêm"); bAdd.addActionListener(e->addNguoi());
        JButton bUpd=new JButton("Sửa"); bUpd.addActionListener(e->updateNguoi());
        JButton bDel=new JButton("Xoá"); bDel.addActionListener(e->delNguoi());
        JButton bReload=new JButton("Tải lại"); bReload.addActionListener(e->reloadNguoi());
        btns.add(bAdd); btns.add(bUpd); btns.add(bDel); btns.add(bReload);

        mdlNguoi = new DefaultTableModel(new Object[]{"Họ tên","CCCD","SDT","Ngày vào ở","Mã phòng"},0){@Override public boolean isCellEditable(int r,int c){return false;}};
        tbNguoi = new JTable(mdlNguoi);
        tbNguoi.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tbNguoi.getSelectionModel().addListSelectionListener(e->{
            int r=tbNguoi.getSelectedRow(); if(r>=0){ int m=tbNguoi.convertRowIndexToModel(r);
                tfN_Ten.setText(mdlNguoi.getValueAt(m,0).toString());
                tfN_CCCD.setText(mdlNguoi.getValueAt(m,1).toString());
                tfN_SDT.setText(mdlNguoi.getValueAt(m,2).toString());
                tfN_Ngay.setText(mdlNguoi.getValueAt(m,3).toString());
                tfN_MaPhong.setText(mdlNguoi.getValueAt(m,4).toString());
            }
        });
        TableRowSorter<DefaultTableModel> sorter=new TableRowSorter<>(mdlNguoi); tbNguoi.setRowSorter(sorter);
        tfN_Search.getDocument().addDocumentListener((SimpleDocListener) e->{ String k=tfN_Search.getText(); sorter.setRowFilter(k.isBlank()?null:RowFilter.regexFilter("(?i)"+PatternUtil.escapeRegex(k))); });

        p.add(form, BorderLayout.NORTH);
        p.add(new JScrollPane(tbNguoi), BorderLayout.CENTER);
        p.add(btns, BorderLayout.SOUTH);
        return p;
    }

    private JPanel buildHoaDonPanel(){
        JPanel p = new JPanel(new BorderLayout(8,8));
        JPanel form = new JPanel(new GridLayout(2,7,8,8));
        tfH_MaPhong=new JTextField(); tfH_Thang=new JTextField(); tfH_Nam=new JTextField(); tfH_TienPhong=new JTextField(); tfH_Dien=new JTextField(); tfH_Nuoc=new JTextField(); tfH_Search=new JTextField();
        form.add(labeled("Mã phòng", tfH_MaPhong));
        form.add(labeled("Tháng", tfH_Thang));
        form.add(labeled("Năm", tfH_Nam));
        form.add(labeled("Tiền phòng", tfH_TienPhong));
        form.add(labeled("Điện", tfH_Dien));
        form.add(labeled("Nước", tfH_Nuoc));
        form.add(labeled("Tìm nhanh", tfH_Search));

        JPanel btns=new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton bAdd=new JButton("Thêm/sửa"); bAdd.addActionListener(e->addOrUpdHoaDon());
        JButton bDel=new JButton("Xoá"); bDel.addActionListener(e->delHoaDon());
        JButton bReload=new JButton("Tải lại"); bReload.addActionListener(e->reloadHoaDon());
        btns.add(bAdd); btns.add(bDel); btns.add(bReload);

        mdlHoaDon = new DefaultTableModel(new Object[]{"Mã phòng","Tháng","Năm","Tiền Phòng","Điện","Nước","Tổng"},0){@Override public boolean isCellEditable(int r,int c){return false;}};
        tbHoaDon = new JTable(mdlHoaDon);
        tbHoaDon.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tbHoaDon.getSelectionModel().addListSelectionListener(e->{
            int r=tbHoaDon.getSelectedRow(); if(r>=0){ int m=tbHoaDon.convertRowIndexToModel(r);
                tfH_MaPhong.setText(mdlHoaDon.getValueAt(m,0).toString());
                tfH_Thang.setText(mdlHoaDon.getValueAt(m,1).toString());
                tfH_Nam.setText(mdlHoaDon.getValueAt(m,2).toString());
                tfH_TienPhong.setText(mdlHoaDon.getValueAt(m,3).toString());
                tfH_Dien.setText(mdlHoaDon.getValueAt(m,4).toString());
                tfH_Nuoc.setText(mdlHoaDon.getValueAt(m,5).toString());
            }
        });
        TableRowSorter<DefaultTableModel> sorter=new TableRowSorter<>(mdlHoaDon); tbHoaDon.setRowSorter(sorter);
        tfH_Search.getDocument().addDocumentListener((SimpleDocListener) e->{ String k=tfH_Search.getText(); sorter.setRowFilter(k.isBlank()?null:RowFilter.regexFilter("(?i)"+PatternUtil.escapeRegex(k))); });

        p.add(form, BorderLayout.NORTH);
        p.add(new JScrollPane(tbHoaDon), BorderLayout.CENTER);
        p.add(btns, BorderLayout.SOUTH);
        return p;
    }

    private JPanel labeled(String title, JComponent field){
        JPanel p=new JPanel(new BorderLayout());
        p.add(new JLabel(title), BorderLayout.NORTH); p.add(field, BorderLayout.CENTER);
        return p;
    }

    private void reloadAll(){ reloadPhong(); reloadNguoi(); reloadHoaDon(); }

    private void reloadPhong(){
        mdlPhong.setRowCount(0);
        for(PhongTro x: ql.listPhong()) mdlPhong.addRow(new Object[]{x.getMa(), x.getGia(), x.getDienTich(), x.getTinhTrang()});
    }
    private void reloadNguoi(){
        mdlNguoi.setRowCount(0);
        for(NguoiThue x: ql.listNguoi()) mdlNguoi.addRow(new Object[]{x.getHoTen(), x.getCccd(), x.getSdt(), x.getNgayVaoO(), x.getMaPhong()});
    }
    private void reloadHoaDon(){
        mdlHoaDon.setRowCount(0);
        for(HoaDon x: ql.listHoaDon()) mdlHoaDon.addRow(new Object[]{x.getMaPhong(), x.getThang(), x.getNam(), x.getTienPhong(), x.getDien(), x.getNuoc(), x.tong()});
    }

    // ACTIONS PHONG
    private void addPhong(){
        try{
            PhongTro p = new PhongTro(tfP_Ma.getText().trim(), Double.parseDouble(tfP_Gia.getText().trim()), Double.parseDouble(tfP_DienTich.getText().trim()), tfP_TinhTrang.getText().trim());
            boolean ok = ql.addPhong(p);
            if(!ok) JOptionPane.showMessageDialog(this, "Mã phòng đã tồn tại!");
            reloadPhong();
        }catch(Exception ex){ JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ!"); }
    }
    private void updatePhong(){
        try{
            PhongTro p = new PhongTro(tfP_Ma.getText().trim(), Double.parseDouble(tfP_Gia.getText().trim()), Double.parseDouble(tfP_DienTich.getText().trim()), tfP_TinhTrang.getText().trim());
            boolean ok = ql.updatePhong(p);
            if(!ok) JOptionPane.showMessageDialog(this, "Không tìm thấy mã phòng!");
            reloadPhong();
        }catch(Exception ex){ JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ!"); }
    }
    private void delPhong(){ String ma=tfP_Ma.getText().trim(); if(ma.isBlank()) return; ql.removePhong(ma); reloadPhong(); }

    // ACTIONS NGUOI
    private void addNguoi(){
        try{
            NguoiThue n = new NguoiThue(tfN_Ten.getText().trim(), tfN_CCCD.getText().trim(), tfN_SDT.getText().trim(), tfN_Ngay.getText().trim(), tfN_MaPhong.getText().trim());
            boolean ok = ql.addNguoi(n); if(!ok) JOptionPane.showMessageDialog(this, "CCCD đã tồn tại!");
            reloadNguoi();
        }catch(Exception ex){ JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ!"); }
    }
    private void updateNguoi(){
        try{
            NguoiThue n = new NguoiThue(tfN_Ten.getText().trim(), tfN_CCCD.getText().trim(), tfN_SDT.getText().trim(), tfN_Ngay.getText().trim(), tfN_MaPhong.getText().trim());
            boolean ok = ql.updateNguoi(n); if(!ok) JOptionPane.showMessageDialog(this, "Không tìm thấy CCCD!");
            reloadNguoi();
        }catch(Exception ex){ JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ!"); }
    }
    private void delNguoi(){ String id=tfN_CCCD.getText().trim(); if(id.isBlank()) return; ql.removeNguoi(id); reloadNguoi(); }

    // ACTIONS HOA DON
    private void addOrUpdHoaDon(){
        try{
            HoaDon h = new HoaDon(tfH_MaPhong.getText().trim(), Integer.parseInt(tfH_Thang.getText().trim()), Integer.parseInt(tfH_Nam.getText().trim()), Double.parseDouble(tfH_TienPhong.getText().trim()), Double.parseDouble(tfH_Dien.getText().trim()), Double.parseDouble(tfH_Nuoc.getText().trim()));
            ql.addOrUpdateHoaDon(h); reloadHoaDon();
        }catch(Exception ex){ JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ!"); }
    }
    private void delHoaDon(){
        try{
            boolean ok = ql.removeHoaDon(tfH_MaPhong.getText().trim(), Integer.parseInt(tfH_Thang.getText().trim()), Integer.parseInt(tfH_Nam.getText().trim()));
            if(!ok) JOptionPane.showMessageDialog(this, "Không tìm thấy hoá đơn!");
            reloadHoaDon();
        }catch(Exception ex){ JOptionPane.showMessageDialog(this, "Thông ti xoá không hợp lệ!"); }
    }

    // Helpers
    private interface SimpleDocListener extends javax.swing.event.DocumentListener{
        default void insertUpdate(javax.swing.event.DocumentEvent e){ changedUpdate(e);} 
        default void removeUpdate(javax.swing.event.DocumentEvent e){ changedUpdate(e);} 
        void changedUpdate(javax.swing.event.DocumentEvent e);
    }
private static class PatternUtil { // escape user regex
    static String escapeRegex(String s) {
        return s.replaceAll(
                "([\\\\.\\^\\$\\|\\(\\)\\[\\]\\{\\}\\*\\+\\?])",
                "\\\\$1"
        );
    }
}
}