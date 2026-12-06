package com.magictype;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import com.magictype.ui.GamePanel;

/**
 * Điểm vào chương trình: tạo cửa sổ và gắn GamePanel vào.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("JAVAction: Bách Khoa");
            GamePanel panel = new GamePanel();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //thoát thì giải phóng bộ nhớ
            frame.add(panel);
            frame.pack();
            frame.setResizable(false); //ngăn thay đổi size
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            panel.requestFocusInWindow(); //cửa sổ hiện lên cái là ko cần click trỏ chuột vào lần nữa
        });
        /* dấu -> là biểu thức Lambda phân tách ()
        chứa tham số của phương thức ko tên (cái này ko có tham số nên trống) với thân hàm hàm đó */
        // invokeLater (tham số là 1 đối tượng kiểu runnable) để open gamewindow dc thực hiện ở luồng EDT riêng nhằm giúp nó mở an toàn, trơn tru
    }
}
