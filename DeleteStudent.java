package studentmanagementsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteStudent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.println("Enter Student ID to Delete:");

            int id = sc.nextInt();

            String query = "DELETE FROM students WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println("Student Deleted Successfully!");

            } else {

                System.out.println("Student ID Not Found!");

            }

        } catch(Exception e) {

            System.out.println(e);

        }
    }
}