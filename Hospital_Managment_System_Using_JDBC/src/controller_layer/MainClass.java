package controller_layer;
import java.util.*;

import dao_layer.Database;
import service_layer.PatientDetails;
import service_layer.PatientOperations;
import service_layer.PatientOperationsIn;
//This Layer is used to coo
public class MainClass {
	public static void main(String[] args) {
		operation();
	}
	public static void options() {
		System.out.println("Choose Options "
				+ "\n1:To add New Patient Record"
				+ "\n2:To Modify status"
				+ "\n3:To Access Patinet Record"
				+ "\n4:To Access All Patient Record"
				+ "\n5:To Delete Patient Record"
				+ "\n6:Exit");
	}
	public static void operation() {
		Scanner sc=new Scanner(System.in);
		MainClass.options();
		boolean option=true;
		while(option) {
			PatientOperationsIn patientOperationsIn=new PatientOperations();
			switch(sc.nextInt()) 
			{
			case 1:System.out.println("**************************************Add New Patient Record***************************************");
			patientOperationsIn.PatientEntry();
			break;
			case 2:System.out.println("************************************** Modify Patient Record***************************************");
				patientOperationsIn.modifyDetails();
			break;
			case 3:System.out.println("**************************************Enter Patient Name to see Patient Record***************************************");
				patientOperationsIn.viewPatientRecordById();
			break;
			case 4:System.out.println("**************************************All Patient Records*********************************");
				patientOperationsIn.viewAllRecords();
			break;
			case 5:System.out.println("***************Delete***********************************");
				patientOperationsIn.delete();
			break;
			case 6:System.out.println("***************Exit***********************************");
			System.out.println("Restart The Server again");
			option=false;
		break;
			default :System.out.println("Choose The Correct Option");
			break;
			}
		}
	}
}
