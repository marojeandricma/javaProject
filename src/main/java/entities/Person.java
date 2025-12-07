package entities;

public non-sealed abstract class Person implements Contactable{
    private String firstName;
    private String lastName;
    private String email;
    private Address address;
    private String phoneNumber;

    public Person(String firstName, String lastName, Address address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public static Person findSalary(Person[] persons, String type) {
        if (persons == null || persons.length == 0) {
            System.out.println("Nema zaposlenika za pretragu");
            return null;
        }

        type = type.toUpperCase();

        Person result = null;

        for (Person p : persons) {
            if (p instanceof Payable payable) {
                if (result == null) result = p;
                else {
                    int compare = payable.calculateSalary().getSalary()
                            .compareTo(((Payable) result).calculateSalary().getSalary());
                    if ("MAX".equalsIgnoreCase(type) && compare > 0) result = p;
                    if ("MIN".equalsIgnoreCase(type) && compare < 0) result = p;
                }
            }
        }
        return result;
    }
}
