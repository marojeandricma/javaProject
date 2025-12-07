package entities;

public sealed interface Contactable permits Person{

    String getEmail();
    String getPhoneNumber();
}
