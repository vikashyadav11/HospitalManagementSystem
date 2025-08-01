package HospitalManagementSystem;

import java.sql.*;

public class ReminderService extends Thread {
    private final Connection connection;

    public ReminderService(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(60000); // sleep for 60 seconds
                String query = "SELECT * FROM appointments WHERE appointment_date = CURDATE()";
                PreparedStatement ps = connection.prepareStatement(query);
                ResultSet rs = ps.executeQuery();

                System.out.println("\n=== [Auto Reminder] Today's Appointments ===");
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    int patientId = rs.getInt("patient_id");
                    int doctorId = rs.getInt("doctor_id");
                    String date = rs.getString("appointment_date");
                    System.out.println("Patient ID: " + patientId + ", Doctor ID: " + doctorId + ", Date: " + date);
                }
                if (!found) {
                    System.out.println("No appointments today.");
                }
                System.out.println("=============================================\n");
            } catch (InterruptedException e) {
                System.out.println("Reminder thread interrupted.");
                break;
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
