package array2D;

public class EmpDriver {
	public static void main(String[] args) {
		EmployeeTCL emp = new EmployeeTCL();
		emp.showEmp();
		emp.addEmp("Piyush");
		emp.showEmp();
		emp.removeEmp("Smith");
		emp.showEmp();
		emp.removeEmp("Blake");
		emp.showEmp();
		emp.rollBack(3);
		emp.showEmp();
		emp.rollBack(1);
		emp.showEmp();
	}
}
