package dao_layer;

import java.util.List;

import service_layer.PatientDetails;

public interface DatabaseIn {
	void insertDetails(String name,long mb,int age,String reason,String status);
	List<PatientDetails> viewAllDetails();
	PatientDetails getDetailsById(int id);
	void modifyDetails(int pid, String status);
	void deleteById(int pid);
}
