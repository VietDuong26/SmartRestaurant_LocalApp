package com.example.localsmartrestaurant.common;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URL;

@Component
@Slf4j
public class ToastNotificationManager {

    private static final int WIDTH = 340;
    private static final int HEIGHT = 90;
    private static final int DISPLAY_TIME = 4000;

    public void showInfo(String title, String message) {
        show(title, message, new Color(35, 125, 85));
    }

    public void showWarning(String title, String message) {
        show(title, message, new Color(190, 130, 35));
    }

    public void showError(String title, String message) {
        show(title, message, new Color(190, 55, 55));
    }

    private void show(String title, String message, Color accent) {
        SwingUtilities.invokeLater(() -> {
            try {
                JWindow window = new JWindow();

                JPanel panel = new JPanel(new BorderLayout(12, 0));
                panel.setBackground(new Color(35, 38, 45));
                panel.setBorder(new EmptyBorder(16, 16, 16, 16));

                JPanel indicator = new JPanel();
                indicator.setBackground(accent);
                indicator.setPreferredSize(new Dimension(4, 50));

                JLabel titleLabel = new JLabel(title);
                titleLabel.setForeground(Color.WHITE);
                titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

                JLabel messageLabel = new JLabel(
                        "<html><body style='width:250px'>"
                                + message + "</body></html>"
                );
                messageLabel.setForeground(new Color(205, 210, 220));
                messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));

                JPanel content = new JPanel();
                content.setOpaque(false);
                content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
                content.add(titleLabel);
                content.add(Box.createVerticalStrut(8));
                content.add(messageLabel);

                panel.add(indicator, BorderLayout.WEST);
                panel.add(content, BorderLayout.CENTER);

                window.setContentPane(panel);
                window.setSize(WIDTH, HEIGHT);

                Dimension screen = Toolkit.getDefaultToolkit()
                        .getScreenSize();

                window.setLocation(
                        screen.width - WIDTH - 20,
                        screen.height - HEIGHT - 60
                );

                window.setAlwaysOnTop(true);
                window.setFocusableWindowState(false);
                window.setVisible(true);

                Timer timer = new Timer(DISPLAY_TIME, e -> {
                    window.dispose();
                });

                timer.setRepeats(false);
                timer.start();

            } catch (Exception e) {
                log.error("Cannot display toast notification", e);
            }
        });
    }
}
