/**
 *
 * @author hoangvip85
 */
package com.mycompany.quanlyphongtro.model;

public final class CSV {
    private CSV(){}

    public static String escape(String s){
        if(s == null) return "";
        boolean needQuote = s.contains(",") || s.contains("\"") || s.contains("\n") || s.contains("\r");
        String t = s.replace("\"", "\"\"");
        return needQuote ? "\"" + t + "\"" : t;
    }

    public static String unescape(String s){
        if(s == null) return "";
        s = s.trim();
        if(s.startsWith("\"") && s.endsWith("\"")){
            s = s.substring(1, s.length()-1).replace("\"\"", "\"");
        }
        return s;
    }

    public static String[] split(String line, int expected){
        String[] out = new String[expected];
        int idx = 0;
        boolean inQ = false;
        StringBuilder cur = new StringBuilder();
        for(int i=0;i<line.length();i++){
            char c = line.charAt(i);
            if(c=='\"'){
                if(inQ && i+1<line.length() && line.charAt(i+1)=='\"'){ // escaped quote
                    cur.append('\"'); i++;
                } else {
                    inQ = !inQ;
                }
            } else if(c==',' && !inQ){
                if(idx < expected){
                    out[idx++] = cur.toString();
                }
                cur.setLength(0);
            } else {
                cur.append(c);
            }
        }
        if(idx < expected){
            out[idx++] = cur.toString();
        }
        for(int i=0;i<expected;i++){
            if(out[i] == null) out[i] = "";
        }
        return out;
    }
}
