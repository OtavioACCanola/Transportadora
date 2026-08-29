package br.com.fretesmvc;

import br.com.fretesmvc.config.AppContext;
import view.MainFrame;
import javax.swing.*;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
            AppContext ctx = new AppContext();
            MainFrame frame = new MainFrame(ctx);
            frame.setVisible(true);
        });
    }
}
