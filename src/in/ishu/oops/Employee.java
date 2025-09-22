package in.ishu.oops;

public class Employee {
	private int empId;
    private String empName;
    private double empSal;
    private String empDepartment;

    public Employee(int empId, String empName, double empSal, String empDepartment) {
        this.empId = empId;
        this.empName = empName;
        this.empSal = empSal;
        this.empDepartment = empDepartment;
    }

    public void setEmpSal(double empSal) {
        this.empSal = empSal;
    }
    
    public void calculate_emp_salary(double sal,int hours_worked){
        
        if(hours_worked > 50){
            int overtime=hours_worked-50;
            double  overtime_amount =(overtime*(sal/50));
         
            this.empSal=sal+overtime_amount;
            System.out.println("Salary after overtime is: "+this.empSal);
        }else{
        
            System.out.println("Salary  is: "+sal);
        }
        
    }

    public double getEmpSal() {
        return empSal;
    }

    
     public void assign_department(String dept_name){
         this.empDepartment=dept_name;
         System.out.println("New Ddepartment is: "+empDepartment);
     }

    public void print_employee_details(){
        System.out.println("Employee id: "+this.empId+
                "\nEmployee name is: "+this.empName+
                "\n Employee salary is: "+this.empSal+
                "\n Employee Department is: "+this.empDepartment);
    }
}
