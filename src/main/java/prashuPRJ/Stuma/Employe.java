package prashuPRJ.Stuma;

public class Employe {
	private long EmpId;
	private String EmpName;
	private double EmpSalery;
	private String EmpEmail;
	private long EmpNum;
	public Employe(long empId, String empName, double empSalery, String empEmail, long empNum) {
		super();
		EmpId = empId;
		EmpName = empName;
		EmpSalery = empSalery;
		EmpEmail = empEmail;
		EmpNum = empNum;
	}
	@Override
	public String toString() {
		return "Employe [EmpId=" + EmpId + ", EmpName=" + EmpName + ", EmpSalery=" + EmpSalery + ", EmpEmail="
				+ EmpEmail + ", EmpNum=" + EmpNum + "]";
	}
	

}
