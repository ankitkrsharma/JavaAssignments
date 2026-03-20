package jdbc;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Jdbc {

    public static void main(String[] args) {
    	
    	
    	
    	//Database details

        String url = "jdbc:mysql://localhost:3306/question2";
        String username = "root";
        String password = "ankit123";
        // Scanner for input
        Scanner sc = new Scanner(System.in);

        try {
        	// Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);
            
            
            
            // Query to create table
//            Statement st = con.createStatement();
//            
//            st.executeUpdate("CREATE TABLE Student (id INT PRIMARY KEY, name VARCHAR(50), marks DOUBLE)");
            
            

            while (true) {

                System.out.println("1. Add Student");
                System.out.println("2. Update Student");
                System.out.println("3. Delete Student");
                System.out.println("4. View All Students");

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                    	
                    	//Taking input from user
                        System.out.print("Enter id: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter marks: ");
                        double marks = sc.nextDouble();
                        
                        // PreparedStatement for inserting data

                        PreparedStatement ps1 = con.prepareStatement("insert into student(id,name,marks) values(?,?,?)");
                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setDouble(3, marks);
                        ps1.executeUpdate();
                        break;

                    case 2:
                    	
                    	//Taking input from user
                        System.out.print("Enter id: ");
                        int uid = sc.nextInt();

                        System.out.print("Enter new marks: ");
                        double umarks = sc.nextDouble();
                        
                        
                        // PreparedStatement for inserting data

                        PreparedStatement ps2 = con.prepareStatement("update student set marks=? where id=?");
                        ps2.setDouble(1, umarks);
                        ps2.setInt(2, uid);
                        ps2.executeUpdate();
                        break;

                    case 3:
                    	
                    	
                    	//Taking input from user
                        System.out.print("Enter id: ");
                        int did = sc.nextInt();

                        PreparedStatement ps3 = con.prepareStatement("delete from student where id=?");
                        ps3.setInt(1, did);
                        ps3.executeUpdate();
                        break;

                    case 4:
                    	
                    	
                    	//Taking input from user
                        PreparedStatement ps4 = con.prepareStatement("select * from student");
                        
                        
                        //Storing data in result set
                        ResultSet rs = ps4.executeQuery();

                        while (rs.next()) {
                            int sid = rs.getInt("id");
                            String sname = rs.getString("name");
                            double smarks = rs.getDouble("marks");

                            System.out.println(sid + " " + sname + " " + smarks);
                        }
                        break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}