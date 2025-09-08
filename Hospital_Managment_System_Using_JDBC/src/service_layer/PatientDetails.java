package service_layer;

public class PatientDetails {
	int patientid;
	String name;
	long mobilenumber;
	int age;
	String reason;
	String status;
	public PatientDetails() {
		
	}
	public PatientDetails(int patientid,String name, long mobilenumber, int age, String reason, String status) {
		super();
		this.patientid=patientid;
		this.name = name;
		this.mobilenumber = mobilenumber;
		this.age = age;
		this.reason = reason;
		this.status = status;
	}
	public int getPatientid() {
		return patientid;
	}
	public void setPatientid(int patientid) {
		this.patientid = patientid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getMobilenumber() {
		return mobilenumber;
	}
	public void setMobilenumber(long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "PatientDetails [patientid=" + patientid + ", name=" + name + ", mobilenumber=" + mobilenumber + ", age="
				+ age + ", reason=" + reason + ", status=" + status + "]";
	}
	
}
