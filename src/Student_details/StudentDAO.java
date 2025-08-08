package Student_details;

import java.sql.*;


public class StudentDAO {

	public void addStudent(Student student) {
		try(Connection con = DB_connect.getConnection())
		{
			String sql="INSERT INTO student(roll_no,name,age) VALUES(?,?,?)";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, student.roll_no); 
			ps.setString(2, student.name);
			ps.setInt(3, student.age);
			ps.executeUpdate();
			System.out.println("Student added successfully");
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public void viewStudent() {
		try(Connection con=DB_connect.getConnection())
		{
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery("SELECT * FROM STUDENT");
			System.out.println("Student List:");
			
			while(rs.next()) {
				System.out.println(rs.getInt("roll_no")+
						"|" +rs.getString("name")+
					           	"|"+rs.getInt("age"));
			}
		}
		catch (Exception e) {
			System.out.println(e);
	}
	}	
	public void updateStudent(int roll_no,Student student) {
		try(Connection con=DB_connect.getConnection()){
			String sql="UPDATE student SET roll_no=?, name=?, age=? WHERE roll_no=?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, student.roll_no);
			ps.setString(2, student.name);
			ps.setInt(3, student.age);
			ps.setInt(4, roll_no);
			
			System.out.println("Updating roll_no=" + roll_no + " to " + student.roll_no + ", " + student.name + ", " + student.age);

			
			int rows=ps.executeUpdate();
			System.out.println(rows>0 ? "Student updated." : "Student not found.");
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public void deleteStudent(int roll_no) {
		try(Connection con=DB_connect.getConnection()){
			String sql="DELETE FROM student WHERE roll_no=?";
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, roll_no);
			int rows=ps.executeUpdate();
			System.out.println(rows>0 ? "Student deleted." : "Student not found.");
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
}






















