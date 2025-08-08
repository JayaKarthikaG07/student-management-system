package Student_details;

import java.util.*;

public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		StudentDAO dao= new StudentDAO();
		
		while(true) {
			System.out.println("\n STUDENT MANAGEMENT SYSTEM");
			System.out.println("1. Add Student");
			System.out.println("2. View Student");
			System.out.println("3. Update Student");
			System.out.println("4. Delete Student");
			System.out.println("5. Exit");
			System.out.println("Enter choice: ");
			int ch=sc.nextInt();
			sc.nextLine();
			
			switch(ch) {
			case 1:
				System.out.print("Enter Roll_no:");
				int roll_no=sc.nextInt();
				sc.nextLine();
				System.out.print("Enter Name:");
				String name=sc.nextLine();
				System.out.print("Enter Age:");
				int age=sc.nextInt();
				dao.addStudent(new Student (roll_no,name,age));
				break;
			case 2:
				dao.viewStudent();
				break;
			case 3:
				System.out.println("Enter Student roll_no to update:");
				int uroll_no=sc.nextInt();
				sc.nextLine();
				System.out.println("New Name: ");
				String uname=sc.nextLine();
				System.out.println("Enter new age: ");
				int uage=sc.nextInt();
				dao.updateStudent(uroll_no, new Student(uroll_no,uname,uage));
				break;
			case 4:
				System.out.println("Enter Student roll_no to Delete: ");
				int did=sc.nextInt();
				dao.deleteStudent(did);
				break;
			case 5:
				System.out.println("Exiting..");
				System.exit(0);
			default:
				System.out.println("Invalid choice..");
			}
			
		}
		

	}

}
