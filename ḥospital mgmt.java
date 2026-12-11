import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class App extends JFrame {
    private DefaultTableModel patientModel;
    private DefaultTableModel appointmentModel;

    public App() {
        setTitle("Hospital Management System");
        setSize(820, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Patients", createPatientsPanel());
        tabs.addTab("Appointments", createAppointmentsPanel());

        add(tabs);
    }

    private JPanel createPatientsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Top Form
        JPanel form = new JPanel(new GridLayout(2, 4, 8, 8));
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField problemField = new JTextField();
        JButton addBtn = new JButton("Add Patient");

        form.add(new JLabel("Patient Name:"));
        form.add(new JLabel("Age:"));
        form.add(new JLabel("Problem / Diagnosis:"));
        form.add(new JLabel(""));

        form.add(nameField);
        form.add(ageField);
        form.add(problemField);
        form.add(addBtn);

        // Center Table
        String[] cols = {"ID", "Patient Name", "Age", "Problem"};
        patientModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(patientModel);

        // Bottom Actions
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton dischargeBtn = new JButton("Discharge Selected Patient");
        bottom.add(dischargeBtn);

        // Button Actions
        addBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String age = ageField.getText().trim();
            String problem = problemField.getText().trim();

            if (name.isEmpty() || age.isEmpty() || problem.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all patient fields.");
                return;
            }
            int id = patientModel.getRowCount() + 1;
            patientModel.addRow(new Object[]{id, name, age, problem});
            nameField.setText("");
            ageField.setText("");
            problemField.setText("");
        });

        dischargeBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select a patient row first.");
            } else {
                patientModel.removeRow(row);
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createAppointmentsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // Top Form
        JPanel form = new JPanel(new GridLayout(2, 4, 8, 8));
        JTextField patientField = new JTextField();
        JComboBox<String> doctorBox = new JComboBox<>(new String[]{
            "Dr. Aarav Sharma (Cardiology)",
            "Dr. Sneha Kulkarni (General)",
            "Dr. Rohan Mehta (Orthopedics)"
        });
        JTextField dateField = new JTextField("2026-12-15");
        JButton bookBtn = new JButton("Book Appointment");

        form.add(new JLabel("Patient Name:"));
        form.add(new JLabel("Select Doctor:"));
        form.add(new JLabel("Date (YYYY-MM-DD):"));
        form.add(new JLabel(""));

        form.add(patientField);
        form.add(doctorBox);
        form.add(dateField);
        form.add(bookBtn);

        // Center Table
        String[] cols = {"ID", "Patient", "Doctor", "Date"};
        appointmentModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(appointmentModel);

        // Bottom Actions
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cancelBtn = new JButton("Cancel Selected Appointment");
        bottom.add(cancelBtn);

        bookBtn.addActionListener(e -> {
            String patient = patientField.getText().trim();
            String doctor = (String) doctorBox.getSelectedItem();
            String date = dateField.getText().trim();

            if (patient.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter patient name and date.");
                return;
            }
            int id = appointmentModel.getRowCount() + 1;
            appointmentModel.addRow(new Object[]{id, patient, doctor, date});
            patientField.setText("");
        });

        cancelBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select an appointment row first.");
            } else {
                appointmentModel.removeRow(row);
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}