package in.ishu.oops;

public class EmployeeDriver {
	public static void main(String[] args) {
		Employee e1=new Employee(101,"JAMES",50000.00,"IT");
	        Employee e2=new Employee(102,"ADAMS",55000.00,"ACCOUNTS");
	        Employee e3=new Employee(103,"RICK",80000.00,"HR");
	        e1.print_employee_details();
	        e2.print_employee_details();
	        e3.print_employee_details();
	        
	        e1.assign_department("SALES");
	        e1.print_employee_details();
	        
	        e1.calculate_emp_salary(50000.00, 115);
	        e2.calculate_emp_salary(e2.getEmpSal(), 45);
		}
}
