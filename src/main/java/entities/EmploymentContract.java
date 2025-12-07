package entities;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class EmploymentContract {

    private Salary salary;
    private LocalDate startDate;
    private LocalDate endDate; // može biti null za neodređeno
    private ContractType contractType;

    private LocalTime arrivalTime;
    private LocalTime leavingTime;

    public Duration  getDailyWorkingDuration() {
        return Duration.between(arrivalTime, leavingTime);
    }

    private EmploymentContract(ContractBuilder builder) {
        this.salary = builder.salary;
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.contractType = builder.contractType;
        this.arrivalTime = builder.arrivalTime;
        this.leavingTime = builder.leavingTime;
    }

    public Salary getSalary() {return salary;}
    public LocalDate getStartDate() {return startDate;}
    public LocalDate getEndDate() {return endDate;}
    public ContractType getContractType() {return contractType;}
    public LocalTime getArrivalTime() {return arrivalTime;}
    public LocalTime getleavingTime() {return leavingTime;}

    public static class ContractBuilder {
        private Salary salary;
        private LocalDate startDate;
        private LocalDate endDate; // može biti null za neodređeno
        private final ContractType contractType;

        private LocalTime arrivalTime;
        private LocalTime leavingTime;

        public ContractBuilder (ContractType contractType) {
            this.contractType = contractType;
        }

        public ContractBuilder setSalary(Salary salary) {
            this.salary = salary;
            return this;
        }
        public ContractBuilder setStartDate(LocalDate startDate) {
            this.startDate = startDate;
            return this;
        }
        public ContractBuilder setEndDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }
        public ContractBuilder setArrivalTime(LocalTime arrivalTime) {
            this.arrivalTime = arrivalTime;
            return this;
        }
        public ContractBuilder setLeavingTime(LocalTime leavingTime) {
            this.leavingTime = leavingTime;
            return this;
        }
        public EmploymentContract build() {return new  EmploymentContract(this);}
    }
}
