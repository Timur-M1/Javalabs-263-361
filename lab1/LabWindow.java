import javax.swing.*;

public class LabWindow {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Лабораторная работа №1");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(320, 260);
        frame.setLayout(null);

        JLabel labelX = new JLabel("x");
        labelX.setBounds(30, 20, 80, 20);
        JTextField fieldX = new JTextField("2");
        fieldX.setBounds(30, 45, 80, 25);

        JLabel labelY = new JLabel("y");
        labelY.setBounds(170, 20, 80, 20);
        JTextField fieldY = new JTextField("6");
        fieldY.setBounds(170, 45, 80, 25);

        JButton button = new JButton("Рассчитать");
        button.setBounds(30, 90, 120, 30);

        JLabel labelResult = new JLabel("Результат");
        labelResult.setBounds(30, 135, 100, 20);
        JTextField fieldResult = new JTextField();
        fieldResult.setBounds(30, 160, 120, 25);
        fieldResult.setEditable(false);

        button.addActionListener(e -> {
            try {
                int x = Integer.parseInt(fieldX.getText().trim());
                int y = Integer.parseInt(fieldY.getText().trim());
                fieldResult.setText(Integer.toString(2 * x + 3 * y));
            } catch (NumberFormatException ex) {
                fieldResult.setText("Ошибка");
            }
        });

        frame.add(labelX);
        frame.add(fieldX);
        frame.add(labelY);
        frame.add(fieldY);
        frame.add(button);
        frame.add(labelResult);
        frame.add(fieldResult);

        frame.setVisible(true);
    }
}
