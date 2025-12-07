package entities;

public non-sealed class Employee extends Person implements Payable{

    private Salary salary;

    public Employee(String firstName, String lastName, Address address, Salary salary) {
        super(firstName, lastName, address);
        this.salary = salary;
    }

    public void setSalary(Salary salary) {
        this.salary = salary;
    }

    @Override
    public Salary calculateSalary() {
        return salary;
    }
}
