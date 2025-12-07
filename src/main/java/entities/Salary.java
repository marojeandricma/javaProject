package entities;

import java.math.BigDecimal;

public class Salary {

    private final SalaryType type;

    private final BigDecimal neto;
    private final BigDecimal bruto1;
    private final BigDecimal bruto2;

    private final BigDecimal coefficient;
    private final BigDecimal baseAmount;

    private final BigDecimal transportAllowance;
    private final int numberOfChildren;
    private final boolean disability;

    private final BigDecimal prirezPercent;
    private final String currency;

    private Salary(SalaryBuilder builder){
        this.type = builder.type;
        this.neto = builder.neto;
        this.bruto1 = builder.bruto1;
        this.bruto2 = builder.bruto2;
        this.coefficient = builder.coefficient;
        this.baseAmount = builder.baseAmount;
        this.transportAllowance = builder.transportAllowance;
        this.numberOfChildren = builder.numberOfChildren;
        this.disability = builder.disability;
        this.prirezPercent = builder.prirezPercent;
        this.currency = builder.currency;
    }

    @Override
    public String toString() {
        return "Neto plaća je " + neto;
    }

    public SalaryType getType() {
        return type;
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

    public BigDecimal getCoefficient() {
        return coefficient;
    }

    public BigDecimal getBaseAmount() {
        return baseAmount;
    }

    public BigDecimal getTransportAllowance() {
        return transportAllowance;
    }

    public int getNumberOfChildren() {
        return numberOfChildren;
    }

    public boolean isDisability() {
        return disability;
    }

    public BigDecimal getPrirezPercent() {
        return prirezPercent;
    }

    public String getCurrency() {
        return currency;
    }

    public static class SalaryBuilder{
        private SalaryType type;
        private BigDecimal neto;
        private BigDecimal bruto1;
        private BigDecimal bruto2;
        private BigDecimal coefficient;
        private BigDecimal baseAmount;
        private BigDecimal transportAllowance;
        private int numberOfChildren;
        private boolean disability;
        private BigDecimal prirezPercent;
        private String currency;

        public SalaryBuilder setType(SalaryType type) {
            this.type = type;
            return this;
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
        public SalaryBuilder setTransportAllowance(BigDecimal transportAllowance) {
            this.transportAllowance = transportAllowance;
            return this;
        }
        public SalaryBuilder setNumberOfChildren(int numberOfChildren) {
            this.numberOfChildren = numberOfChildren;
            return this;
        }
        public SalaryBuilder setDisability(boolean disability) {
            this.disability = disability;
            return this;
        }
        public SalaryBuilder setPrirezPercent(BigDecimal prirezPercent) {
            this.prirezPercent = prirezPercent;
            return this;
        }
        public SalaryBuilder setCurrency(String currency) {
            this.currency = currency;
            return this;
        }
        public Salary build(){
            return new Salary(this);
        }
    }
}
