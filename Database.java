package Student_Data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Database {
	public static void main(String[] args) throws SQLException {
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/std_details","root", "Logesh@29");
		
		String createTable="CREATE TABLE IF NOT EXISTS STUDENT_DATA("
				+ "Student_id INT PRIMARY KEY,"
				+ "Student_name VARCHAR(150),"
				+ "Student_gender CHAR(1),"
				+ "Student_dob DATE,"
				+ "Student_cls VARCHAR(5),"
				+ "Student_grade CHAR(2),"
				+ "Student_rollno VARCHAR(15),"
				+ "Student_attpercent INT,"
				+ "Student_result CHAR(1),"
				+ "Student_aadhar VARCHAR(12),"
				+ "Student_contact VARCHAR(10),"
				+ "Student_address VARCHAR(20))";
		
		Statement stmt = con.createStatement();
		stmt.executeUpdate(createTable);
		System.out.println("Table Created Successfully");
	
		
		
		try (Scanner user = new Scanner(System.in)) {
			System.out.println("1.Insert Student Details\n2.Update Student Details\n3.Delete Student Data");
			System.out.print("Enter Choise:");
			int choice=user.nextInt();
			
			switch(choice)
			{
				case 1:
					Scanner sc=new Scanner(System.in);
					System.out.print("Enter Student id:");
					int Student_id=sc.nextInt();
					System.out.print("Enter Student name:");
					String Student_name=sc.next();
					System.out.print("Enter Student Gender(M/F):");
					char Student_gender=sc.next().charAt(0);
					System.out.print("Enter Student DOB(YYYY-MM-DD):");
					String Student_dob=sc.next();
					System.out.print("Enter Student Class:");
					String Student_cls=sc.next();
					System.out.print("Enter Student Grade:");
					char Student_grade=sc.next().charAt(0);
					System.out.print("Enter Student Roll Number:");
					String Student_rollno=sc.next();
					System.out.print("Enter Student Attendance Percentage /100:");
					int Student_attpercent=sc.nextInt();
					System.out.print("Enter Student result ststus(P/F):");
					char Student_result=sc.next().charAt(0);
					System.out.print("Enter Student Aadhar Number:");
					String Student_aadhar=sc.next();
					System.out.print("Enter Student Contact Number:");
					String Student_contact=sc.next();
					System.out.print("Enter Student Address:");
					String Student_address=sc.next();
					
					Insert(Student_id,Student_name,Student_gender,Student_dob,Student_cls,Student_grade,Student_rollno,Student_attpercent,Student_result,Student_aadhar,Student_contact,Student_address);
					break;
					
				case 2:
					Scanner up=new Scanner(System.in);
					System.out.print("Enter Student name:");
					String Student_name1=up.next();
					System.out.print("Enter Student Gender(M/F):");
					char Student_gender1=up.next().charAt(0);
					System.out.print("Enter Student DOB(YYYY-MM-DD):");
					String Student_dob1=up.next();
					System.out.print("Enter Student Class:");
					String Student_cls1=up.next();
					System.out.print("Enter Student Grade:");
					char Student_grade1=up.next().charAt(0);
					System.out.print("Enter Student Roll Number:");
					String Student_rollno1=up.next();
					System.out.print("Enter Student Attendance Percentage /100:");
					int Student_attpercent1=up.nextInt();
					System.out.print("Enter Student result ststus(P/F):");
					char Student_result1=up.next().charAt(0);
					System.out.print("Enter Student Aadhar Number:");
					String Student_aadhar1=up.next();
					System.out.print("Enter Student Contact Number:");
					String Student_contact1=up.next();
					System.out.print("Enter Student Address:");
					String Student_address1=up.next();
					System.out.print("Enter Student update ID:");
					int Student_id1=up.nextInt();
					
					Update(Student_name1,Student_gender1,Student_dob1, Student_cls1,Student_grade1,Student_rollno1,Student_attpercent1,Student_result1,Student_aadhar1,Student_contact1,Student_address1,Student_id1);
					break;
					
				case 3:
					Scanner d=new Scanner(System.in);
					System.out.print("Enter Student id:");
					int Student_id2=d.nextInt();
					
					Delete(Student_id2);
					break;
			}
		}
					
				
		}
		public static void Insert(int Student_id,String Student_name,char Student_gender,String Student_dob,String Student_cls,char Student_grade,String Student_rollno,int Student_attpercent,char Student_result,String Student_aadhar,String Student_contact,String Student_address){
			try {
				Class.forName("com.mysql.cj.jdbc.Driver"); // 1 ->Insert Driver
				String dburl="jdbc:mysql://localhost:3306/std_details?user=root&password=Logesh@29";
				Connection con=DriverManager.getConnection(dburl);
				String query="INSERT INTO STUDENT_DATA(STUDENT_ID,STUDENT_NAME,STUDENT_GENDER,STUDENT_DOB,STUDENT_CLS,STUDENT_GRADE,STUDENT_ROLLNO,STUDENT_ATTPERCENT,STUDENT_RESULT,STUDENT_AADHAR,STUDENT_CONTACT,STUDENT_ADDRESS)VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
				PreparedStatement pmt=con.prepareStatement(query);
				pmt.setInt(1,Student_id);
				pmt.setString(2, Student_name);
				pmt.setString(3, String.valueOf(Student_gender));
				pmt.setDate(4, java.sql.Date.valueOf(Student_dob));
				pmt.setString(5, Student_cls);
				pmt.setString(6, String.valueOf(Student_grade));
				pmt.setString(7, Student_rollno);
				pmt.setInt(8, Student_attpercent);
				pmt.setString(9, String.valueOf(Student_result));
				pmt.setString(10, Student_aadhar);
				pmt.setString(11, Student_contact);
				pmt.setString(12, Student_address);
				int count=pmt.executeUpdate();
				if(count>0) {
					System.out.println("Details Inserted");
				}else {
					System.out.println("Try again");
				}
				con.close();
				pmt.close();
			}catch(ClassNotFoundException | SQLException e) {
				e.printStackTrace();
			}
		}
		public static void Update(String Student_name1,char Student_gender1,String Student_dob1,String Student_cls1,char Student_grade1,String Student_rollno1,int Student_attpercent1,char Student_result1,String Student_aadhar1,String Student_contact1,String Student_address1,int Student_id1) {
		
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				String dburl="jdbc:mysql://localhost:3306/std_details?user=root&password=Logesh@29";
				Connection con=DriverManager.getConnection(dburl);
				String query="UPDATE STUDENT_DATA SET STUDENT_NAME=?,STUDENT_GENDER=?,STUDENT_DOB=?,STUDENT_CLS=?,STUDENT_GRADE=?,STUDENT_ROLLNO=?,STUDENT_ATTPERCENT=?,STUDENT_RESULT=?,STUDENT_AADHAR=?,STUDENT_CONTACT=?,STUDENT_ADDRESS=? WHERE STUDENT_ID=?";
				PreparedStatement pmt=con.prepareStatement(query);
				pmt.setString(1, Student_name1);
				pmt.setString(2, String.valueOf(Student_gender1));
				pmt.setDate(3,java.sql.Date.valueOf(Student_dob1));
				pmt.setString(4, Student_cls1);
				pmt.setString(5, String.valueOf(Student_grade1));
				pmt.setString(6, Student_rollno1);
				pmt.setInt(7, Student_attpercent1);
				pmt.setString(8, String.valueOf(Student_result1));
				pmt.setString(9, Student_aadhar1);
				pmt.setString(10, Student_contact1);
				pmt.setString(11, Student_address1);
				pmt.setInt(12, Student_id1);
				 int count=pmt.executeUpdate();
			      if(count>0) {
			        System.out.println("Update for given id:"+Student_id1);
			      }else {
			        System.out.println("try again : invalid id:"+Student_id1);
			      }
			      con.close();
			      pmt.close();
			}catch(ClassNotFoundException | SQLException e) {
				e.printStackTrace();
			}
		}
		public static void Delete(int Student_id2) {
			try {
			      Class.forName("com.mysql.cj.jdbc.Driver");
			      String dburl="jdbc:mysql://localhost:3306/std_details?user=root&password=Logesh@29";
			      Connection con=DriverManager.getConnection(dburl);
			      String query="DELETE FROM STUDENT_DATA WHERE STUDENT_ID=?";
			      PreparedStatement pmt=con.prepareStatement(query);
			      pmt.setInt(1, Student_id2);
			      int count=pmt.executeUpdate();
			      if(count>0) {
			        System.out.println("Deleted");
			      }else {
			        System.out.println("Try again");
			      }
			      con.close();
			      pmt.close();
			    }catch(ClassNotFoundException | SQLException e) {
			      e.printStackTrace();

			  }
			
		}
}
				
			
			

	


