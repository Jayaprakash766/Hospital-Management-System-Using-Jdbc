package dao_layer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import service_layer.PatientDetails;

public class Database implements DatabaseIn
{
	PatientDetails details=new PatientDetails();
	String url="jdbc:mysql://localhost:3306/hospitalmanagement";
	String user="root";
	String password="12345";
	@Override
	public void insertDetails(String name,long mobilenumber,int age,String reason,String status) {
		// This Method is used to insert data into database
		Random random=new Random();
		int randomnum=3999+random.nextInt(4999);
		try {
			Connection connection=DriverManager.getConnection(url,user,password);
			PreparedStatement preparedStatement=connection.prepareStatement("insert into patientdetails values (?,?,?,?,?,?)");
			System.out.println("Connection successfull");
			preparedStatement.setString(1,name);
			preparedStatement.setLong(2,mobilenumber);
			preparedStatement.setInt(3,age);
			preparedStatement.setString(4,reason);
			preparedStatement.setString(5,status);
			preparedStatement.setInt(6,randomnum);
			int inserted=preparedStatement.executeUpdate();
			if(inserted>0)
				System.out.println("Inserted Successfully");
			else
				System.out.println("Not Inserted");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Override
	public void modifyDetails(int pid,String status) {
		try {
			Connection connection=DriverManager.getConnection(url,user,password);
			String update="update patientdetails set status=? where patientid=?";
			PreparedStatement preparedStatement=connection.prepareStatement(update);
			preparedStatement.setString(1, status);
			preparedStatement.setInt(2, pid);
			int updated=preparedStatement.executeUpdate();
			if(updated!=0)
				System.out.println("Updated Successfully");
			else
				System.out.println("Not Updated");
		}catch(SQLException s) {
			s.printStackTrace();
		}
	}
	@Override
	public List<PatientDetails> viewAllDetails() {
		//This method is used to Retrieve all patient data from database
		try {
			Connection connection=DriverManager.getConnection(url,user,password);
			String select="select * from patientdetails";
			List<PatientDetails> list=new ArrayList<PatientDetails>();
			PreparedStatement preparedStatement=connection.prepareStatement(select);
			ResultSet resultSet=preparedStatement.executeQuery();
			while(resultSet.next()) {
				list.add(new PatientDetails(resultSet.getInt("patientid"),resultSet.getString("patientname"),
						resultSet.getLong("mobilenumber"),resultSet.getInt("age"), 
						resultSet.getString("reason"), resultSet.getString("status")));
			}
			return list;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	@Override
	public PatientDetails getDetailsById(int id) {
		//This Method is used to Retrieve Patient data by name.
		try {
			Connection connection=DriverManager.getConnection(url,user,password);
			String select="select * from patientdetails where patientid=?";
			PreparedStatement preparedStatement=connection.prepareStatement(select);
			preparedStatement.setInt(1,id);
			ResultSet resultSet=preparedStatement.executeQuery();
			if(resultSet.next())
			{
				details.setPatientid(resultSet.getInt("patientid"));
				details.setName(resultSet.getString("patientname"));
				details.setMobilenumber(resultSet.getLong("mobilenumber"));
				details.setAge(resultSet.getInt("age"));
				details.setReason(resultSet.getString("reason"));
				details.setStatus(resultSet.getString("status"));
				return details;
			}
			else
				System.out.println("No Data Is Present");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;	
	}
	@Override
	public void deleteById(int pid) {
		try {
			Connection connection=DriverManager.getConnection(url,user,password);
			String update="delete from patientdetails where patientid=?";
			PreparedStatement preparedStatement=connection.prepareStatement(update);
			preparedStatement.setInt(1, pid);
			int updated=preparedStatement.executeUpdate();
			if(updated!=0)
				System.out.println("Deleted Successfully");
			else
				System.out.println("Patient Id is not found");
		}catch(SQLException s) {
			s.printStackTrace();
		}
	}
}
