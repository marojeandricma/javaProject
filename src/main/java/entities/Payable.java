package entities;

public sealed interface Payable permits Employee, CEO{

    Salary calculateSalary();
}
