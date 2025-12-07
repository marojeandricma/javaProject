package entities;

public class Address {
    private String street;
    private String houseNumber;
    private String city;
    private String postalCode;
    private String country;

    private Address(AddressBuilder builder){
        this.city = builder.city;
        this.houseNumber = builder.houseNumber;
        this.street = builder.street;
        this.country = builder.country;
        this.postalCode = builder.postalCode;
    }

    public String getCity() {
        return city;
    }
    public String getHouseNumber() {
        return houseNumber;
    }
    public String getStreet() {
        return street;
    }
    public String getCountry() {
        return country;
    }
    public String getPostalCode() {
        return postalCode;
    }

    @Override
    public String toString() {
        return this.getCity() + " " + this.getHouseNumber() + " " + this.getStreet() + " " + this.getCountry() + " " + this.getPostalCode();
    }

    public static class AddressBuilder{
        private String city;
        private String houseNumber;
        private String street;
        private String country;
        private String postalCode;


        public AddressBuilder(){
        }

        public AddressBuilder setCity(String city){
            this.city = city;
            return this;
        }
        public AddressBuilder setHouseNumber(String houseNumber){
            this.houseNumber = houseNumber;
            return this;
        }
        public AddressBuilder setStreet(String street){
            this.street = street;
            return this;
        }
        public AddressBuilder setCountry(String country){
            this.country = country;
            return this;
        }
        public AddressBuilder setPostalCode(String postalCode){
            this.postalCode = postalCode;
            return this;
        }

        public Address build(){
            return new Address(this);
        }
    }
}
