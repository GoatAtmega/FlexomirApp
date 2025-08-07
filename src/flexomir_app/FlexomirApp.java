package flexomir_app;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class FlexomirApp extends JFrame {
    private JLabel logoLabel;
    private Timer timer;
    private int xPosition = 0;

    public FlexomirApp() {
        setTitle("ООО «Флексомир-В»");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Создаем панель для содержимого
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout());

        try {
            // Загружаем логотип
            BufferedImage logoImage = ImageIO.read(getClass().getResource("/images/logo_flexomir.png"));
            ImageIcon icon = new ImageIcon(logoImage);
            logoLabel = new JLabel(icon);
            
            // Центрируем логотип
            JPanel centerPanel = new JPanel();
            centerPanel.setLayout(null); // Для абсолютного позиционирования
            logoLabel.setBounds(0, 200, logoImage.getWidth(), logoImage.getHeight());
            centerPanel.add(logoLabel);
            centerPanel.setPreferredSize(new Dimension(800, 400));
            
            contentPanel.add(centerPanel, BorderLayout.CENTER);
            
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Ошибка загрузки логотипа: " + e.getMessage(), 
                                        "Ошибка", JOptionPane.ERROR_MESSAGE);
        }

        add(contentPanel);

        // Настройка анимации
        timer = new Timer(50, e -> {
            animateLogo();
        });
        timer.start();
    }

    private void animateLogo() {
        if (logoLabel != null) {
            xPosition += 5;
            if (xPosition > getWidth()) {
                xPosition = -logoLabel.getIcon().getIconWidth();
            }
            logoLabel.setLocation(xPosition, 200);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Устанавливаем системный стиль
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new FlexomirApp().setVisible(true);
        });
    }
}