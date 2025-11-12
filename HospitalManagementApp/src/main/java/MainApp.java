
import com.hospital.dao.*;
import com.hospital.model.*;
import java.util.*;

public class MainApp {

    private static Scanner sc = new Scanner(System.in);
    private static DoctorDAO doctorDAO = new DoctorDAO();
    private static PatientDAO patientDAO = new PatientDAO();
    private static AppointmentDAO appointmentDAO = new AppointmentDAO();

    public static void main(String[] args) {
        System.out.println("===== Hospital Management System =====");
        int choice;
        do {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Manage Doctors");
            System.out.println("2. Manage Patients");
            System.out.println("3. Manage Appointments");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: doctorMenu(); break;
                case 2: patientMenu(); break;
                case 3: appointmentMenu(); break;
                case 0: System.out.println("Exiting... Goodbye!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    // Doctor Menu
    private static void doctorMenu() {
        int ch;
        do {
            System.out.println("\n--- Doctor Menu ---");
            System.out.println("1. Add Doctor");
            System.out.println("2. View All Doctors");
            System.out.println("3. Update Doctor Specialization");
            System.out.println("4. Delete Doctor");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter doctor name: ");
                    sc.nextLine();
                    String dname = sc.nextLine();
                    System.out.print("Enter specialization: ");
                    String spec = sc.nextLine();
                    doctorDAO.addDoctor(new Doctor(0, dname, spec));
                    break;

                case 2:
                    doctorDAO.getAllDoctors().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter doctor ID to update: ");
                    int did = sc.nextInt();
                    System.out.print("Enter new specialization: ");
                    sc.nextLine();
                    String newSpec = sc.nextLine();
                    doctorDAO.updateDoctor(did, newSpec);
                    break;

                case 4:
                    System.out.print("Enter doctor ID to delete: ");
                    int delDid = sc.nextInt();
                    doctorDAO.deleteDoctor(delDid);
                    break;

                case 0: break;
                default: System.out.println("Invalid choice!");
            }
        } while (ch != 0);
    }

    // Patient Menu
    private static void patientMenu() {
        int ch;
        do {
            System.out.println("\n--- Patient Menu ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Update Patient Age");
            System.out.println("4. Delete Patient");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter patient name: ");
                    sc.nextLine();
                    String pname = sc.nextLine();
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter gender: ");
                    sc.nextLine();
                    String gender = sc.nextLine();
                    patientDAO.addPatient(new Patient(0, pname, age, gender));
                    break;

                case 2:
                    patientDAO.getAllPatients().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter patient ID to update: ");
                    int pid = sc.nextInt();
                    System.out.print("Enter new age: ");
                    int newAge = sc.nextInt();
                    patientDAO.updatePatient(pid, newAge);
                    break;

                case 4:
                    System.out.print("Enter patient ID to delete: ");
                    int delPid = sc.nextInt();
                    patientDAO.deletePatient(delPid);
                    break;

                case 0: break;
                default: System.out.println("Invalid choice!");
            }
        } while (ch != 0);
    }

    // Appointment Menu
    private static void appointmentMenu() {
        int ch;
        do {
            System.out.println("\n--- Appointment Menu ---");
            System.out.println("1. Add Appointment");
            System.out.println("2. View All Appointments");
            System.out.println("3. Delete Appointment");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter Doctor ID: ");
                    int did = sc.nextInt();
                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();
                    System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
                    sc.nextLine();
                    String date = sc.nextLine();
                    appointmentDAO.addAppointment(new Appointment(0, did, pid, date));
                    break;

                case 2:
                    appointmentDAO.getAllAppointments().forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("Enter Appointment ID to delete: ");
                    int aid = sc.nextInt();
                    appointmentDAO.deleteAppointment(aid);
                    break;

                case 0: break;
                default: System.out.println("Invalid choice!");
            }
        } while (ch != 0);
    }
}
