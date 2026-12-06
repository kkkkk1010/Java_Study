
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;

public class GamePanel extends JPanel {

    public GamePanel() {
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 잔디 배경
        g.setColor(new Color(80, 160, 80));
        g.fillRect(0, 0, 800, 600);

        // 잔디 장식
        g.setColor(new Color(100, 180, 100));

        g.fillRect(50, 50, 20, 20);
        g.fillRect(150, 120, 20, 20);
        g.fillRect(300, 80, 20, 20);
        g.fillRect(500, 200, 20, 20);
        g.fillRect(650, 400, 20, 20);
        g.fillRect(200, 450, 20, 20);

        // 화면 중앙에 표시할 글자
        g.setColor(Color.WHITE);
        g.drawString("My First RPG", 350, 30);
    }
}
