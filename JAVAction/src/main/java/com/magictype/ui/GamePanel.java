package com.magictype.ui;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener; // đây là 1 interface
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener; // interface
import javax.swing.JPanel; //JPanel là lớp con thừa kế từ JComponent (class này có method paintComponent(Graphics g) )
import javax.swing.Timer;

import com.magictype.game.Game;
import com.magictype.render.Renderer;

import static com.magictype.config.GameConfig.H;
import static com.magictype.config.GameConfig.W;

/**
 * Khung vẽ Swing: chạy vòng lặp thời gian, nhận phím và chuyển cho Game / Renderer.
 */
public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private final Game game = new Game();
    private final Renderer renderer = new Renderer(game);
    private long lastNanos = System.nanoTime(); //nanoTime() trả về 1 gtri tgian ko cụ thể bất kỳ của hệ thg 

    public GamePanel() {
        setPreferredSize(new Dimension(W, H));
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        addKeyListener(this);
        new Timer(16, this).start(); //mỗi 16ms thì phát ra 1 ActionEvent
    }

    /** Mỗi ~16ms: cập nhật game rồi vẽ lại. */
    @Override
    public void actionPerformed(ActionEvent e) {
        long now = System.nanoTime();
        double dt = Math.min(0.05, (now - lastNanos) / 1e9); //1e9 là 10^9 và 0.05 là phòng trừ nếu hiệu kia quá lớn do lỗi, lag,...
        lastNanos = now;
        game.update(dt);
        repaint(); //đây là 1 method của JComponent, gọi nó thì nó sẽ gọi paintComponent (ta ko tự đg gọi paintComponent)
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        Graphics2D g = (Graphics2D) g0.create();
        renderer.render(g);
        g.dispose();
    }

    @Override
    public void keyPressed(KeyEvent e) { // hàm trg interface KeyListener
        switch (e.getKeyCode()) {
            case KeyEvent.VK_ENTER: game.pressEnter(); break;
            case KeyEvent.VK_ESCAPE: game.togglePause(); break;
            case KeyEvent.VK_BACK_SPACE: game.pressBackspace(); break;
            case KeyEvent.VK_TAB: game.pressTab(); break; // mới bổ sung review
            default: break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) { //hàm của KeyListener
        char c = e.getKeyChar();
        if (c == KeyEvent.CHAR_UNDEFINED) return;
        game.keyTyped(c);
    }

    @Override
    public void keyReleased(KeyEvent e) { }
}
