package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class MainWindows extends JFrame {

    public MainWindows() {
        setTitle("Компьютерная графика — Парк    |    F1 — управление    |    F2 — количество объектов");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ParkScene scene = new ParkScene();
        setContentPane(new DrawPanel(scene));
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindows window = new MainWindows();
            window.setVisible(true);
        });
    }
}
