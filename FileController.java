/**
 *
 * @author hoangvip85
 */
package com.mycompany.quanlyphongtro.storage;

import com.mycompany.quanlyphongtro.model.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class FileController {
    private final Path dataDir;
    private final Path phongFile;
    private final Path nguoiFile;
    private final Path hdFile;

    public FileController(){
        this("data");
    }
    public FileController(String dir){
        dataDir = Paths.get(dir);
        phongFile = dataDir.resolve("phong.csv");
        nguoiFile = dataDir.resolve("nguoithue.csv");
        hdFile    = dataDir.resolve("hoadon.csv");
        ensure();
    }
    private void ensure(){
        try{ if(!Files.exists(dataDir)) Files.createDirectories(dataDir);
             if(!Files.exists(phongFile)) Files.createFile(phongFile);
             if(!Files.exists(nguoiFile)) Files.createFile(nguoiFile);
             if(!Files.exists(hdFile))    Files.createFile(hdFile);
        } catch(IOException e){ throw new RuntimeException(e); }
    }

    public List<PhongTro> loadPhong(){
        List<PhongTro> list=new ArrayList<>();
        try(BufferedReader br=Files.newBufferedReader(phongFile, StandardCharsets.UTF_8)){
            String line; while((line=br.readLine())!=null){ if(line.trim().isEmpty()) continue; list.add(PhongTro.fromCSV(line)); }
        } catch(IOException e){ e.printStackTrace(); }
        return list;
    }
    public List<NguoiThue> loadNguoi(){
        List<NguoiThue> list=new ArrayList<>();
        try(BufferedReader br=Files.newBufferedReader(nguoiFile, StandardCharsets.UTF_8)){
            String line; while((line=br.readLine())!=null){ if(line.trim().isEmpty()) continue; list.add(NguoiThue.fromCSV(line)); }
        } catch(IOException e){ e.printStackTrace(); }
        return list;
    }
    public List<HoaDon> loadHoaDon(){
        List<HoaDon> list=new ArrayList<>();
        try(BufferedReader br=Files.newBufferedReader(hdFile, StandardCharsets.UTF_8)){
            String line; while((line=br.readLine())!=null){ if(line.trim().isEmpty()) continue; list.add(HoaDon.fromCSV(line)); }
        } catch(IOException e){ e.printStackTrace(); }
        return list;
    }

    public void savePhong(Collection<PhongTro> list){ writeLines(phongFile, list.stream().map(PhongTro::toCSV).toList()); }
    public void saveNguoi(Collection<NguoiThue> list){ writeLines(nguoiFile, list.stream().map(NguoiThue::toCSV).toList()); }
    public void saveHoaDon(Collection<HoaDon> list){ writeLines(hdFile, list.stream().map(HoaDon::toCSV).toList()); }

    private void writeLines(Path file, List<String> lines){
        try(BufferedWriter bw=Files.newBufferedWriter(file, StandardCharsets.UTF_8)){
            for(String s: lines){ bw.write(s); bw.newLine(); }
        } catch(IOException e){ e.printStackTrace(); }
    }
}
