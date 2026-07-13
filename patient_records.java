PROJECT : PATIENT RECORD SYSTEM
Patient Class:
public class Patient{
    private int PatientId;
    private String PatientName;
    private String Disease;
    private double Billamount;
    public Patient(int PatientId,String PatientName,String Disease,double Billamount) {
        this.PatientId=PatientId;
        this.PatientName=PatientName;
        this.Disease=Disease;
        this.Billamount=Billamount;   
    } 
    public int getPatientId(){
return PatientId;
    }  
    public String getPatientName()  {
        return PatientName;
    } 
    public String getDisease(){
        return Disease;
    }
    public double getBillamount(){
        return Billamount;
    }
}
PatientDAO Class:
import java.sql.*;
public class PatientDAO {
    // CREATE
    public void addPatient(Patient p) {
        try (Connection con = DBUtil1.getConnection();
             PreparedStatement ps = con.prepareStatement(
                "INSERT INTO patient_recordsystem VALUES (?, ?, ?, ?)")) {
            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getPatientName());
            ps.setString(3, p.getDisease());
            ps.setDouble(4, p.getBillamount());

            ps.executeUpdate();
            System.out.println("Patient details Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    // READ
    public void viewPatient() {
        try (Connection con = DBUtil1.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM patient_recordsystem")) {

            System.out.println("\n---Patients---");
            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getString(3) + " | " +
                    rs.getDouble(4) + " | " );  
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void updatePatient(int PatientId, String newDisease, double Billamount) {
        try (Connection con = DBUtil1.getConnection();
             PreparedStatement ps = con.prepareStatement(
                "UPDATE patient_recordsystem SET disease=?, billamount=? WHERE patient_id=?")) {

            ps.setString(1, newDisease);
            ps.setDouble(2, Billamount);
            ps.setInt(3, PatientId);
            ps.executeUpdate();
            System.out.println("Patient Updated");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void deletePatient(int Patient_id) {
        try (Connection con = DBUtil1.getConnection();
             PreparedStatement ps = con.prepareStatement(
                "DELETE FROM patient_recordsystem WHERE Patient_id=?")) {

            ps.setInt(1,Patient_id);
            ps.executeUpdate();
            System.out.println("Patient Deleted");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
DBUtil1 Class:
import java.sql.*;
public class DBUtil1{
    public static Connection getConnection()throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/patient_recordsystem","root","root");
    }
}
PatientApp Class:
import java.util.Scanner;
public class PatientApp{
    public static void main(String arg[]) {
        Scanner sc=new Scanner(System.in);
        PatientDAO dao=new PatientDAO();
        System.out.println("1.Add Patient");
        System.out.println("2.View Patient");
        System.out.println("3.Update Patient");
        System.out.println("4.Delete Patient");
        System.out.print("Enter your choice:");
        int ch=sc.nextInt();
        switch(ch)
        {
         case 1:
         System.out.print("Enter PatientId:");
         int id =sc.nextInt();

         System.out.print("Enter Patientname:");
         String name=sc.next();

         System.out.print("Enter Disease:");
         String disease=sc.next();

         System.out.print("Enter Billamount:");
         double billamount=sc.nextDouble();

         Patient p=new Patient(id,name,disease,billamount);
         dao.addPatient(p);
         break;
         case 2:
         dao.viewPatient();
         break;
         case 3:
                System.out.print("Patient ID: ");
                int nid = sc.nextInt();
                System.out.print("New Disease: ");
                String ndisease = sc.next();
                System.out.print("Billamount: ");
                double  nbill= sc.nextDouble();

                dao.updatePatient(nid, ndisease, nbill);
                break;
        case 4:
                System.out.print("Patient_id: ");
                int pid = sc.nextInt();
                dao.deletePatient(pid);
                break;
         default:
            System.out.println("Invalid choice");
        }
        sc.close();
    }
}