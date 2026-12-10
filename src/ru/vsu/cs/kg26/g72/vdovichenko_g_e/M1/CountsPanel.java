package ru.vsu.cs.kg26.g72.vdovichenko_g_e.M1;

import javax.swing.*;
import java.awt.*;

class CountsPanel extends JPanel {
    private final JSpinner clouds, mountains, trees, benches, lamps, flowers, stars;

    CountsPanel(ParkCounts counts) {
        setLayout(new GridLayout(0, 2, 14, 6));
        clouds = addField("Облака", counts.clouds(), ParkCounts.MAX_CLOUDS);
        mountains = addField("Горы", counts.mountains(), ParkCounts.MAX_MOUNTAINS);
        trees = addField("Деревья", counts.trees(), ParkCounts.MAX_TREES);
        benches = addField("Скамейки", counts.benches(), ParkCounts.MAX_BENCHES);
        lamps = addField("Фонари", counts.lamps(), ParkCounts.MAX_LAMPS);
        flowers = addField("Цветы", counts.flowers(), ParkCounts.MAX_FLOWERS);
        stars = addField("Звёзды ночью", counts.stars(), ParkCounts.MAX_STARS);
    }

    private JSpinner addField(String name, int value, int max) {
        JSpinner field = new JSpinner(new SpinnerNumberModel(value, 0, max, 1));
        field.setName(name);
        field.setEditor(new JSpinner.NumberEditor(field, "0"));
        // Оставляем введённый текст до проверки, даже когда фокус перешёл на кнопку.
        editor(field).setFocusLostBehavior(JFormattedTextField.PERSIST);
        JLabel label = new JLabel(name + " (0–" + max + ")");
        label.setLabelFor(field);
        add(label);
        add(field);
        return field;
    }

    private JFormattedTextField editor(JSpinner field) {
        return ((JSpinner.NumberEditor) field.getEditor()).getTextField();
    }

    private int read(JSpinner field) {
        String text = editor(field).getText().trim();
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("«" + field.getName() + "» — введите целое число.");
        }
    }

    ParkCounts getCounts() {
        return new ParkCounts(read(clouds), read(mountains), read(trees),
                read(benches), read(lamps), read(flowers), read(stars));
    }

    static void showDialog(Component parent, ParkScene scene) {
        CountsPanel panel = new CountsPanel(scene.getCounts());
        String[] options = {"Применить", "Случайный парк", "Отмена"};
        while (true) {
            int choice = JOptionPane.showOptionDialog(parent, panel, "Количество объектов",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                    null, options, options[0]);
            if (choice == 1) {
                scene.randomize();
                return;
            }
            if (choice != 0) {
                return; // Отмена или закрытие окна.
            }

            try {
                ParkCounts counts = panel.getCounts();
                scene.setCounts(counts);
                return;
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(parent, ex.getMessage(),
                        "Проверьте количество", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
