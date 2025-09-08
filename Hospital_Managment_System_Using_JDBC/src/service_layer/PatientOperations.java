package service_layer;

import java.util.List;
import java.util.Scanner;

import controller_layer.MainClass;
import dao_layer.Database;
import dao_layer.DatabaseIn;

public class PatientOperations implements PatientOperationsIn{
	DatabaseIn databaseIn=new Database();
	Scanner scanner=new Scanner(System.in);
	@Override
	public void PatientEntry() {
		
		//This Layer is used to Perform Insertion Operation
		System.out.println("Enter Patient Name");
		String name=scanner.next();
		System.out.println("Enter Mobile Number");
		long mb=scanner.nextLong();
		System.out.println("Enter Age");
		int age=scanner.nextInt();
		System.out.println("Enter Reason");
		String reason=scanner.next();
		System.out.println("Enter Status 'Discharge or Admitted or OP' ");
		String status=scanner.next();
		databaseIn.insertDetails(name,mb,age,reason,status);
		try {
			PatientOperations.eqls();
			Thread.sleep(1300);
			MainClass.options();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@Override
	public void modifyDetails() {
		System.out.println("Enter Patient Id & Enter Status");
		databaseIn.modifyDetails(scanner.nextInt(),scanner.next());
		try {
			PatientOperations.eqls();
			Thread.sleep(1300);
			MainClass.options();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@Override
	public void viewPatientRecordById() {
		System.out.println("Enter Patient Id");
		PatientDetails details=databaseIn.getDetailsById(scanner.nextInt());
		PatientOperations.eqls();
		System.out.format("%-13s %-13s %-13s %-13s %-13s %-13s", "Id","Name","Mobile","Age","Reason","status");
		System.out.println();
		PatientOperations.eqls();
		System.out.format("%-13s %-13s %-13s %-13s %-13s %-13s",details.getPatientid(),details.getName(),details.getMobilenumber(),details.getAge(),details.getReason(),details.getStatus());
		System.out.println();		
		try {
			PatientOperations.eqls();
			Thread.sleep(1300);
			MainClass.options();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@Override
	public void viewAllRecords() {
		// TODO Auto-generated method stub
		Database database=new Database();
		List<PatientDetails> viewAllDetails = database.viewAllDetails();
		PatientOperations.eqls();
		System.out.format("%-13s %-13s %-13s %-13s %-13s %-13s", "Id","Name","Mobile","Age","Reason","status");
		System.out.println();
		PatientOperations.eqls();
		for(PatientDetails details:viewAllDetails)
		{
			System.out.format("%-13s %-13s %-13s %-13s %-13s %-13s",details.getPatientid(),details.getName(),details.getMobilenumber(),details.getAge(),details.getReason(),details.getStatus());
			System.out.println();
			
		}
		try {
			PatientOperations.eqls();
			Thread.sleep(1300);
			MainClass.options();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public  static void eqls() {
		System.out.println("===========================================================================================");
	}
	@Override
	public void delete() {
		PatientOperations.eqls();
		System.out.println("Enter Patient Id To Delete");
		databaseIn.deleteById(scanner.nextInt());
		
	}
}
