package entities;

import java.math.BigDecimal;

public class Salary {

    private final BigDecimal mio1;
    private final BigDecimal mio2;
    private final BigDecimal zdravstveno;
    private final BigDecimal doprinosi;
    private final BigDecimal poreznaOsnovica;
    private final BigDecimal osobniOdbitak;
    private final BigDecimal porez;
    private final BigDecimal prirez;
    private final BigDecimal ukupniPorez;
    private final BigDecimal neto;
    private final BigDecimal bruto1;
    private final BigDecimal bruto2;

    private final SalaryType type;
    private final BigDecimal coefficient;
    private final BigDecimal baseAmount;
    private final Integer numberOfChildren;
    private final String currency;

    private Salary(SalaryBuilder builder){
        this.type = builder.type;
        this.neto = builder.neto;
        this.bruto1 = builder.bruto1;
        this.bruto2 = builder.bruto2;
        this.coefficient = builder.coefficient;
        this.baseAmount = builder.baseAmount;
        this.numberOfChildren = builder.numberOfChildren;
        this.currency = builder.currency;
        this.porez = builder.porez;
        this.prirez = builder.prirez;
        this.ukupniPorez = builder.ukupniPorez;
        this.mio1 = builder.mio1;
        this.mio2 = builder.mio2;
        this.zdravstveno = builder.zdravstveno;
        this.doprinosi = builder.doprinosi;
        this.poreznaOsnovica = builder.poreznaOsnovica;
        this.osobniOdbitak = builder.osobniOdbitak;
    }

    @Override
    public String toString() {
        return "Neto plaća je " + neto;
    }

    public BigDecimal getMio1() {
        return mio1;
    }

    public BigDecimal getMio2() {
        return mio2;
    }

    public BigDecimal getZdravstveno() {
        return zdravstveno;
    }

    public BigDecimal getDoprinosi() {
        return doprinosi;
    }

    public BigDecimal getPoreznaOsnovica() {
        return poreznaOsnovica;
    }

    public BigDecimal getOsobniOdbitak() {
        return osobniOdbitak;
    }

    public BigDecimal getPorez() {
        return porez;
    }

    public BigDecimal getPrirez() {
        return prirez;
    }

    public BigDecimal getUkupniPorez() {
        return ukupniPorez;
    }


    public BigDecimal getNeto() {
        return neto;
    }

    public BigDecimal getBruto1() {
        return bruto1;
    }

    public BigDecimal getBruto2() {
        return bruto2;
    }

    public SalaryType getType() {
        return type;
    }

    public BigDecimal getCoefficient() {
        return coefficient;
    }

    public BigDecimal getBaseAmount() {
        return baseAmount;
    }

    public Integer getNumberOfChildren() {
        return numberOfChildren;
    }

    public String getCurrency() {
        return currency;
    }

    public static class SalaryBuilder{
        private BigDecimal mio1;
        private BigDecimal mio2;
        private BigDecimal zdravstveno;
        private BigDecimal doprinosi;
        private BigDecimal poreznaOsnovica;
        private BigDecimal osobniOdbitak;
        private BigDecimal porez;
        private BigDecimal prirez;
        private BigDecimal ukupniPorez;
        private BigDecimal neto;
        private BigDecimal bruto1;
        private BigDecimal bruto2;

        private final SalaryType type;
        private BigDecimal coefficient;
        private BigDecimal baseAmount;
        private Integer numberOfChildren;
        private String currency;

        public SalaryBuilder(SalaryType type) {
            this.type = type;
        }
        public SalaryBuilder setNeto(BigDecimal neto) {
            this.neto = neto;
            return this;
        }
        public SalaryBuilder setBruto1(BigDecimal bruto1) {
            this.bruto1 = bruto1;
            return this;
        }
        public SalaryBuilder setBruto2(BigDecimal bruto2) {
            this.bruto2 = bruto2;
            return this;
        }
        public SalaryBuilder setCoefficient(BigDecimal coefficient) {
            this.coefficient = coefficient;
            return this;
        }
        public SalaryBuilder setBaseAmount(BigDecimal baseAmount) {
            this.baseAmount = baseAmount;
            return this;
        }

        public SalaryBuilder setNumberOfChildren(Integer numberOfChildren) {
            this.numberOfChildren = numberOfChildren;
            return this;
        }

        public SalaryBuilder setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public SalaryBuilder setMio1(BigDecimal mio1) {
            this.mio1 = mio1;
            return this;
        }
        public SalaryBuilder setMio2(BigDecimal mio2) {
            this.mio2 = mio2;
            return this;
        }
        public SalaryBuilder setZdravstveno(BigDecimal zdravstveno) {
            this.zdravstveno = zdravstveno;
            return this;
        }
        public SalaryBuilder setDoprinosi(BigDecimal doprinosi) {
            this.doprinosi = doprinosi;
            return this;
        }
        public SalaryBuilder setPorez(BigDecimal porez) {
            this.porez = porez;
            return this;
        }
        public SalaryBuilder setPrirez(BigDecimal prirez) {
            this.prirez = prirez;
            return this;
        }
        public SalaryBuilder setUkupniPorez(BigDecimal ukupniPorez) {
            this.ukupniPorez = ukupniPorez;
            return this;
        }
        public SalaryBuilder setOsobniOdbitak(BigDecimal osobniOdbitak) {
            this.osobniOdbitak = osobniOdbitak;
            return this;
        }
        public SalaryBuilder setPoreznaOsnovica(BigDecimal poreznaOsnovica) {
            this.poreznaOsnovica = poreznaOsnovica;
            return this;
        }

        public Salary build(){
            Salary salary = new Salary(this);
            return SalaryCalculationService.calculateSalary(salary);
        }
        public Salary buildWithoutCalculation(){
            return new Salary(this);
        }

    }
}
