/**
 *
 * @author hoangvip85
 */
package com.mycompany.quanlyphongtro;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
