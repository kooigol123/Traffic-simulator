package javamenu;

import java.awt.*;
import javax.swing.*;

public class Tutorial extends JPanel {

    public Tutorial(Menu host) {

        setLayout(new BorderLayout());
        setBackground(new Color(166, 166, 166));

        // ชั้นกลาง (ไว้แปะปุ่มซ้ายล่าง/ขวาล่าง)
        JLayeredPane centerLayer = new JLayeredPane();
        centerLayer.setLayout(null);
        add(centerLayer, BorderLayout.CENTER);

        // ใช้ปุ่มสไตล์ pixel ของคุณ
        JButton BtnBack = createPixelButton("BACK");
        JButton BtnNext = createPixelButton("NEXT");

        // ตัวอย่าง event (กลับเมนู / ทำอย่างอื่นตามต้องการ)
        BtnBack.addActionListener(e -> host.showCard("menu"));
        BtnNext.addActionListener(e -> System.out.println("NEXT clicked"));

        centerLayer.add(BtnBack, JLayeredPane.PALETTE_LAYER);
        centerLayer.add(BtnNext, JLayeredPane.PALETTE_LAYER);

        // จัดตำแหน่งอิงขนาดจริงของ pane เสมอ
        centerLayer.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                int w = centerLayer.getWidth();
                int h = centerLayer.getHeight();
                Dimension f = BtnBack.getPreferredSize();
                Dimension l = BtnNext.getPreferredSize();

                // ซ้ายล่าง / ขวาล่าง (margin 20px)
                BtnBack.setBounds(20, h - f.height - 20, f.width, f.height);
                BtnNext.setBounds(w - l.width - 20, h - l.height - 20, l.width, l.height);
            }
        });
    }

    // ===== ปุ่มสไตล์ Pixel (ตามที่ให้มา) =====
    private JButton createPixelButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Press Start 2P", Font.PLAIN, 18)); // ต้องมีฟอนต์นี้ในระบบหรือโหลดจาก resource มาก่อน
        btn.setBackground(new Color(49, 33, 90));
        btn.setPreferredSize(new Dimension(170, 57));
        btn.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        btn.setOpaque(true);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(new Color(80, 50, 130)); }
            @Override public void mouseExited (java.awt.event.MouseEvent e) { btn.setBackground(new Color(49, 33, 90)); }
            @Override public void mousePressed(java.awt.event.MouseEvent e) { btn.setBackground(new Color(20, 10, 60)); }
            @Override public void mouseReleased(java.awt.event.MouseEvent e) { btn.setBackground(new Color(80, 50, 130)); }
        });
        return btn;
    }
}
