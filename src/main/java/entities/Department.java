package entities;

public class Department {

    private String departmentName;
    private Employee[] departmentEmployees;

    public Department(String departmentName, Employee[] departmentEmployees) {
        this.departmentName = departmentName;
        this.departmentEmployees = departmentEmployees;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public Employee[] getDepartmentEmployees() {
        return departmentEmployees;
    }

    public void setDepartmentEmployees(Employee[] departmentEmployees) {
        this.departmentEmployees = departmentEmployees;
    }
}
