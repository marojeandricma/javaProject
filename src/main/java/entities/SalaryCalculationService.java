package entities;

import java.math.BigDecimal;

public class SalaryCalculationService {
    // --- KONSTANTE ---
    private static final BigDecimal MIO_1 = new BigDecimal("0.15");
    private static final BigDecimal MIO_2 = new BigDecimal("0.05");
    private static final BigDecimal HEALTH = new BigDecimal("0.165");

    private static final BigDecimal POREZ = new BigDecimal("0.20");
    private static final BigDecimal PRIREZ = new BigDecimal("0.18");
    private static final BigDecimal BASE_DEDUCTION = new BigDecimal("530.90");
    private static final BigDecimal CHILD_DEDUCTION = new BigDecimal("250");

    public static Salary calculateSalary(Salary salary){
        return switch (salary.getType()){
            case NETO -> calculateFromNeto(salary);
            case BRUTO -> calculateFromBruto(salary);
            case COEFICIENT -> calculateFromCoefficient(salary);
        };
    }

    private static Salary calculateFromBruto(Salary salary){
        BigDecimal bruto1 = salary.getBruto1();
        BigDecimal mio1 = bruto1.multiply(MIO_1);
        BigDecimal mio2 = bruto1.multiply(MIO_2);
        BigDecimal zdravstveno = bruto1.multiply(HEALTH);
        BigDecimal doprinosi = mio1.add(mio2).add(zdravstveno);
        Integer brojDjece;
        if (salary.getNumberOfChildren() == null){
            brojDjece = 0;
        }else{
            brojDjece = salary.getNumberOfChildren();
        }
        BigDecimal osobniOdbitak = CHILD_DEDUCTION.multiply(BigDecimal.valueOf(brojDjece))
                .add(BASE_DEDUCTION);
        BigDecimal poreznaOsnovica = salary.getBruto1().subtract(doprinosi)
                .subtract(osobniOdbitak);
        if (poreznaOsnovica.compareTo(BigDecimal.ZERO) <= 0){
            poreznaOsnovica = BigDecimal.ZERO;
        }
        BigDecimal porez = poreznaOsnovica.multiply(POREZ);
        BigDecimal prirez = porez.multiply(PRIREZ);
        BigDecimal ukupniPorez = porez.add(prirez);
        BigDecimal neto = bruto1.subtract(doprinosi).subtract(ukupniPorez);
        BigDecimal bruto2 = bruto1.add(bruto1.multiply(HEALTH));

        Salary.SalaryBuilder salaryBuilder = new Salary.SalaryBuilder(salary.getType());
        salaryBuilder.setBruto1(bruto1);
        salaryBuilder.setBruto2(bruto2);
        salaryBuilder.setMio1(mio1);
        salaryBuilder.setMio2(mio2);
        salaryBuilder.setCoefficient(salary.getCoefficient());
        salaryBuilder.setNumberOfChildren(brojDjece);
        salaryBuilder.setBaseAmount(salary.getBaseAmount());
        salaryBuilder.setZdravstveno(zdravstveno);
        salaryBuilder.setDoprinosi(doprinosi);
        salaryBuilder.setPorez(porez);
        salaryBuilder.setPrirez(prirez);
        salaryBuilder.setUkupniPorez(ukupniPorez);
        salaryBuilder.setNeto(neto);
        salaryBuilder.setPoreznaOsnovica(poreznaOsnovica);
        salaryBuilder.setCurrency(salary.getCurrency());
        salaryBuilder.setOsobniOdbitak(osobniOdbitak);
        return salaryBuilder.buildWithoutCalculation();
    }
    private static Salary calculateFromNeto(Salary salary){
        //todo
        return salary;
    }
    private static Salary calculateFromCoefficient(Salary salary){
        //todo
        return salary;
    }
}
