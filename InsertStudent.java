package studentmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Student Name:");
            String name = sc.nextLine();

            System.out.println("Enter Student Age:");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Student Course:");
            String course = sc.nextLine();

            String query = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Student Added Successfully!");

            }

        } catch (Exception e) {

            System.out.println(e);

        }
    }
}