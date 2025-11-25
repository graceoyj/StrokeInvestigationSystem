package stroke;

import javax.swing.*;
import java.awt.*;
import java.net.URL;
import java.util.List;

public class MainUI {

    private final JFrame frame = new JFrame("Stroke Investigation System");
    private final JComboBox<String> patientCombo = new JComboBox<>();
    private final JLabel patientImageLabel = new JLabel();
    private final JLabel patientInfoLabel = new JLabel();
    private final JTextArea examsTextArea = new JTextArea();

    private final List<Patient> patients;

    public MainUI(List<Patient> patients) {
        this.patients = patients;
        initUI();
    }

    private void initUI() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 500);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Select patient:"));

        for (Patient p : patients)
            patientCombo.addItem(p.getName());

        patientCombo.addActionListener(e -> showPatient(patientCombo.getSelectedIndex()));
        top.add(patientCombo);
        frame.add(top, BorderLayout.NORTH);

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        patientImageLabel.setPreferredSize(new Dimension(300, 300));
        left.add(patientImageLabel);
        left.add(patientInfoLabel);

        frame.add(left, BorderLayout.WEST);

        JPanel right = new JPanel(new BorderLayout());
        right.setBorder(BorderFactory.createTitledBorder("Examinations"));

        examsTextArea.setEditable(false);
        right.add(new JScrollPane(examsTextArea), BorderLayout.CENTER);

        frame.add(right, BorderLayout.CENTER);

        if (!patients.isEmpty()) {
            patientCombo.setSelectedIndex(0);
            showPatient(0);
        }

        frame.setVisible(true);
    }

    private void showPatient(int index) {
        Patient p = patients.get(index);

        try {
            ImageIcon icon = new ImageIcon(p.getPictureUrl());
            Image scaled = icon.getImage().getScaledInstance(300, 300, Image.SCALE_SMOOTH);
            patientImageLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception ignored) {}

        patientInfoLabel.setText(
                "<html><b>" + p.getName() + "</b><br>Age: " + p.getAge() + "</html>"
        );

        StringBuilder sb = new StringBuilder();
        for (Examination ex : p.getExaminations()) {
            sb.append(ex.getTechnicalLog()).append("\n");
        }
        examsTextArea.setText(sb.toString());
    }
}
