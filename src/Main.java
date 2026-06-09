import finch.Finch;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import static java.awt.event.KeyEvent.*;

void main() {
    var finch = new Finch();
    var frame = new JFrame("ccc");
    var canvas = new Canvas();

    canvas.setPreferredSize(new Dimension(800, 800));
    canvas.setFocusable(true);
    frame.add(canvas);
    frame.pack();
    frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
    canvas.createBufferStrategy(2);

    var pressedKeys = new HashSet<Integer>();
    canvas.addKeyListener(new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            pressedKeys.add(e.getKeyCode());
        }

        @Override
        public void keyReleased(KeyEvent e) {
            pressedKeys.remove(e.getKeyCode());
        }
    });
    var keys = pressedKeys;

    while (true) {
        var l = 0;
        var r = 0;

        if (keys.contains(VK_W)) {
            l = 100;
            r = 100;
        }
        if (keys.contains(VK_S)) {
            l = -30;
            r = -30;
        }
        if (keys.contains(VK_A)) {
            r = 50;
        }
        if (keys.contains(VK_D)) {
            l = 50;
        }
        finch.setMotors(l, r);
    }

    
}
