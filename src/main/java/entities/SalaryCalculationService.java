package entities;

import java.math.BigDecimal;

public class SalaryCalculationService {


    // --- KONSTANTE ---
    private static final BigDecimal MIO_1 = new BigDecimal("0.15");
    private static final BigDecimal MIO_2 = new BigDecimal("0.05");
    private static final BigDecimal HEALTH = new BigDecimal("0.165");

    private static final BigDecimal TAX = new BigDecimal("0.20");
    private static final BigDecimal BASE_DEDUCTION = new BigDecimal("530.90");
    private static final BigDecimal CHILD_DEDUCTION = new BigDecimal("250");

    public Salary calculateSalary(Salary salary){
        return switch (salary.getType()){
            case NETO -> calculateFromNeto(salary);
            case BRUTO -> calculateFromBruto(salary);
            case COEFICIENT -> calculateFromCoefficient(salary);
        };
    }

    private Salary calculateFromBruto(Salary salary){

        return salary;
    }
    private Salary calculateFromNeto(Salary salary){
        return salary;
    }
    private Salary calculateFromCoefficient(Salary salary){
        return salary;
    }
}
