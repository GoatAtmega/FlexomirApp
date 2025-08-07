package flexomir_app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import javax.imageio.ImageIO;

public class FlexomirApp extends JFrame {
    private BackgroundPanel backgroundPanel;
    private ArrayList<Snowflake> snowflakes;
    private Timer animationTimer;
    private Timer treeTimer;
    private BufferedImage logoImage;
    private BufferedImage treeImage;
    private boolean showTree = false;
    private int treeAlpha = 0;
    private Random random;

    public FlexomirApp() {
        setTitle("ООО «Флексомир-В» - Новогоднее приложение");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        random = new Random();
        
        // Загружаем изображения
        loadImages();
        
        // Создаем панель с фоном
        backgroundPanel = new BackgroundPanel();
        backgroundPanel.setLayout(null);
        add(backgroundPanel);
        
        // Инициализируем снежинки
        initializeSnowflakes();
        
        // Настройка таймеров анимации
        setupTimers();
        
        // Запускаем анимацию
        animationTimer.start();
        treeTimer.start();
    }
    
    private void loadImages() {
        try {
            // Загружаем логотип компании
            logoImage = ImageIO.read(getClass().getResource("/images/logo_flexomir.png"));
        } catch (IOException e) {
            System.out.println("Логотип не найден, будет использован цветной фон");
            e.printStackTrace();
        }
        
        try {
            // Можно создать простую елку программно, если изображение недоступно
            createSimpleTree();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void createSimpleTree() {
        // Создаем простую елку программно
        treeImage = new BufferedImage(150, 200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = treeImage.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Рисуем елку
        g2d.setColor(new Color(34, 139, 34)); // Темно-зеленый
        
        // Нижний треугольник
        int[] x1 = {75, 25, 125};
        int[] y1 = {180, 80, 80};
        g2d.fillPolygon(x1, y1, 3);
        
        // Средний треугольник
        int[] x2 = {75, 35, 115};
        int[] y2 = {140, 60, 60};
        g2d.fillPolygon(x2, y2, 3);
        
        // Верхний треугольник
        int[] x3 = {75, 45, 105};
        int[] y3 = {100, 40, 40};
        g2d.fillPolygon(x3, y3, 3);
        
        // Ствол дерева
        g2d.setColor(new Color(139, 69, 19)); // Коричневый
        g2d.fillRect(65, 180, 20, 20);
        
        // Украшения
        g2d.setColor(Color.RED);
        g2d.fillOval(70, 50, 8, 8);
        g2d.fillOval(50, 90, 6, 6);
        g2d.fillOval(95, 70, 6, 6);
        
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(60, 70, 6, 6);
        g2d.fillOval(85, 95, 6, 6);
        g2d.fillOval(75, 120, 6, 6);
        
        g2d.dispose();
    }
    
    private void initializeSnowflakes() {
        snowflakes = new ArrayList<>();
        // Создаем 100 снежинок
        for (int i = 0; i < 100; i++) {
            snowflakes.add(new Snowflake(
                random.nextInt(getWidth()),
                random.nextInt(getHeight()),
                random.nextInt(3) + 1, // размер 1-3
                random.nextInt(3) + 1  // скорость 1-3
            ));
        }
    }
    
    private void setupTimers() {
        // Таймер для анимации снежинок
        animationTimer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateSnowflakes();
                backgroundPanel.repaint();
            }
        });
        
        // Таймер для появления елки
        treeTimer = new Timer(10000, new ActionListener() { // Через 10 секунд
            @Override
            public void actionPerformed(ActionEvent e) {
                showTree = true;
                // Анимация появления елки
                Timer fadeInTimer = new Timer(50, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        treeAlpha += 5;
                        if (treeAlpha >= 255) {
                            treeAlpha = 255;
                            ((Timer)e.getSource()).stop();
                        }
                        backgroundPanel.repaint();
                    }
                });
                fadeInTimer.start();
            }
        });
    }
    
    private void updateSnowflakes() {
        for (Snowflake snowflake : snowflakes) {
            snowflake.update(getWidth(), getHeight());
        }
    }
    
    // Класс для снежинки
    class Snowflake {
        private int x, y, size, speed;
        private float opacity;
        
        public Snowflake(int x, int y, int size, int speed) {
            this.x = x;
            this.y = y;
            this.size = size;
            this.speed = speed;
            this.opacity = random.nextFloat() * 0.5f + 0.5f; // 0.5 - 1.0
        }
        
        public void update(int maxWidth, int maxHeight) {
            y += speed;
            x += random.nextInt(3) - 1; // Немного колебаний по горизонтали
            
            // Если снежинка вышла за пределы экрана
            if (y > maxHeight) {
                y = -10;
                x = random.nextInt(maxWidth);
            }
            if (x > maxWidth) {
                x = 0;
            } else if (x < 0) {
                x = maxWidth;
            }
        }
        
        public void draw(Graphics2D g2d) {
            g2d.setColor(new Color(1.0f, 1.0f, 1.0f, opacity));
            g2d.fillOval(x, y, size, size);
        }
    }
    
    // Панель с фоном и анимацией
    class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int width = getWidth();
            int height = getHeight();
            
            // Рисуем градиентный фон (ночное небо)
            GradientPaint gradient = new GradientPaint(
                0, 0, new Color(25, 25, 112), // Темно-синий
                0, height, new Color(0, 0, 51) // Почти черный
            );
            g2d.setPaint(gradient);
            g2d.fillRect(0, 0, width, height);
            
            // Рисуем логотип компании как фон (если доступен)
            if (logoImage != null) {
                // Центрируем логотип
                int logoX = (width - logoImage.getWidth()) / 2;
                int logoY = (height - logoImage.getHeight()) / 3;
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f)); // Прозрачность
                g2d.drawImage(logoImage, logoX, logoY, null);
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
            } else {
                // Если логотип недоступен, рисуем текст
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Arial", Font.BOLD, 24));
                FontMetrics fm = g2d.getFontMetrics();
                String text = "ООО «Флексомир-В»";
                int textWidth = fm.stringWidth(text);
                g2d.drawString(text, (width - textWidth) / 2, height / 3);
            }
            
            // Рисуем снежинки
            for (Snowflake snowflake : snowflakes) {
                snowflake.draw(g2d);
            }
            
            // Рисуем елку, если пора
            if (showTree) {
                if (treeImage != null) {
                    g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, treeAlpha / 255.0f));
                    int treeX = (width - treeImage.getWidth()) / 2;
                    int treeY = height - treeImage.getHeight() - 50;
                    g2d.drawImage(treeImage, treeX, treeY, null);
                }
                
                // Рисуем надпись "С Новым Годом!"
                g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 36));
                FontMetrics fm = g2d.getFontMetrics();
                String newText = "С Новым Годом!";
                int textWidth = fm.stringWidth(newText);
                g2d.drawString(newText, (width - textWidth) / 2, height - 20);
            }
            
            g2d.dispose();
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