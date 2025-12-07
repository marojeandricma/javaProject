package entities;

public final class CEO extends Person implements Payable{

    private Salary salary;

    public CEO(String firstName, String lastName, Address address, Salary salary) {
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
