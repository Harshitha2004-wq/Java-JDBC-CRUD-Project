package studentmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Student ID to Update:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter New Name:");
            String name = sc.nextLine();

            System.out.println("Enter New Age:");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter New Course:");
            String course = sc.nextLine();

            String query = "UPDATE students SET name=?, age=?, course=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println("Student Updated Successfully!");

            } else {

                System.out.println("Student ID Not Found!");

            }

        } catch(Exception e) {

            System.out.println(e);

        }
    }
}
