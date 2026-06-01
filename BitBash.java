import javax.swing.JFrame;

public class BitBash {
    public static void main(String[] args) {
        System.setProperty("apple.laf.useScreenMenuBar", "true");
        JFrame window = new JFrame("Bit-Bash");
        GamePanel gamePanel = new GamePanel();

        window.add(gamePanel);
        window.pack(); 
        
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setLocationRelativeTo(null); 
        window.setVisible(true);

        gamePanel.startGameThread();
    }
}