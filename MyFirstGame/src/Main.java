import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("My First RPG");

        // 게임 화면 생성
        GamePanel gamePanel = new GamePanel();

        // 게임 화면을 창에 추가
        frame.add(gamePanel);

        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        frame.setVisible(true);
    }
}