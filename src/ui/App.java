package ui;

import javax.swing.SwingUtilities;
import service.EnrollmentService;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new MainFrame(EnrollmentService.withSampleStudents()).setVisible(true));
    }
}