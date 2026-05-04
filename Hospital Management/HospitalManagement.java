//package Hospital Management;

import java.util.ArrayList;
import java.util.Scanner;

class Patient{
    private static int counterId = 1;
    int id = 1;
    private String name;
    private int age;
    private String gender;
    public Patient(String name , int age, String gender){
        this.id = counterId++;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    public int getId(){
        return id;
    }
    public String toString(){
        return "Patient ID: "+id+", Patient name:"+ name+", Patient age: "+age+",,  Patient gender: "+gender;
    }
}

class Doctor{
   
    private static int counterId = 1;
    int id = 1;
    private String name;
    private String Speciality;
    
    public Doctor(String name , String Speciality){
        this.id = counterId++;
        this.name = name;
        this.Speciality = Speciality;    
    }
    public int getId(){
        return id;
    }
    public String toString(){
        return "Doctor ID: "+id+", Doctor name:"+ name+", Doctor speciality: "+Speciality;
    }
}
class Appointment{
    private Patient patient;
    private Doctor doctor;
    private String date;
    public Appointment(Patient patient,Doctor doctor, String date){
        this.patient = patient; 
        this.date = date;
        this.doctor = doctor;
    }
    public String toString(){
        return "Appointment: [Patient "+ patient+ " Doctor "+ doctor+" Date "+date+"]";
    }
}

public class HospitalManagement {
    private static ArrayList<Patient> patients = new ArrayList<>();
    private static ArrayList<Doctor> doctors = new ArrayList<>();
    private static ArrayList<Appointment> appointments = new ArrayList<>();
    public static void main(String[] args) {
        int choice;
                do {
                Scanner sc = new Scanner(System.in);
                
                System.out.println("Hospital Management System");
                System.out.println("1. Add Patient");
                System.out.println("2. Add doctor");
                System.out.println("3. Schedule Appointment");
                System.out.println("4. View Patient");
                System.out.println("5. View doctor");
                System.out.println("6. View Appointments");
                System.out.println("0. Exit");
                System.out.println("Enter your choice");
                choice = sc.nextInt();
        
                switch (choice) {
                    case 1:
                    AddPatient(sc);
                        break;
                    case 2:
                    AddDoctor(sc);
                        break;
                    case 3:
                    AddAppointments(sc);
                    break;
                    case 4:
                    viewPatient();
                        break;
                    case 5:
                    viewdoctor();
                        break;
                    case 6:
                    viewAppointments();
                        break;
                    case 0:
                    System.out.println("Exiting.....");
                        break;
                
                    default:
                    System.out.println("Invalid choice, please try again....");
                        break;
                } 
            }
                while (choice != 0);
                
    }
    private static void AddPatient(Scanner sc){
        System.out.println("Enter patient name: ");
        String name = sc.next();
        System.out.println("Enter Patient age: ");
        int age = sc.nextInt();
        System.out.println("Enter Patient gender: ");
        String gender = sc.next();
        Patient patient = new Patient(name, age, gender);
        patients.add(patient);
        System.out.println("Patient added succesfully! ");
    }
    private static void AddDoctor(Scanner sc){
        System.out.println("Enter Doctor name: ");
        String name = sc.next();
        System.out.println("Enter Doctor speciality: ");
        String speciality = sc.next();
        Doctor doctor = new Doctor(name, speciality);
        doctors.add(doctor);
        System.out.println("Doctor added succesfully! ");
    }
    private static void AddAppointments(Scanner sc){
        System.out.println("Enter Patient Id: ");
        int patientId = sc.nextInt();
        System.out.println("Enter Doctor id:");
        int doctorId = sc.nextInt();
        System.out.println("Enter appointment date(YYYY-MM-DD): ");
        String date = sc.next();
        Patient patient =findPatientById(patientId);
        Doctor doctor = findDoctorById(doctorId);
        if(patient!=null && doctor!= null){
            Appointment appointment = new Appointment(patient, doctor, date);
            appointments.add(appointment);
            System.out.println("Appointments Added Successfully");
        }
        else{
            System.out.println("Invalid Patient ID or Doctor ID.");
        }
    }
    private static void viewPatient(){
        System.out.println("List of Patients: ");
        for(Patient patient: patients){
            System.out.println(patients);
        }
    }
    private static void viewdoctor(){
        System.out.println("List of Doctors: ");        
        for(Doctor doctor : doctors){
            System.out.println(doctors);
        }
    }
    private static void viewAppointments(){
        System.out.println("List of appointments: ");
        for(Appointment appointment : appointments){
            System.out.println(appointments);
        }
    }
    private static Patient findPatientById(int id){
        for (Patient patient :patients) {
            if(patient.getId()==id){
                return patient;
            }
        }
        return null;
    }
    private static Doctor findDoctorById(int id){
        for(Doctor doctor : doctors){
            if(doctor.getId()==id){
            return doctor;
            }
        }
        return null;
   
    }
}
