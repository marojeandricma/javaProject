package app;

import entities.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.Scanner;

import static utilities.InputUtils.*;


public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    private static final int BROJ_ADRESA = 3;
    private static final int BROJ_ZAPOSLENIKA = 3;
    private static final int BROJ_ODJELA = 3;
    private static final int BROJ_DIREKTORA = 2;
    static void main(String[] args) {

        log.info("pokrenut program");

       Address[] addresses = new Address[BROJ_ADRESA];
       Employee[] employees = new Employee[BROJ_ZAPOSLENIKA];
       Department[] departments = new Department[BROJ_ODJELA];
       CEO[] ceos = new CEO[BROJ_DIREKTORA];


       Scanner sc = new Scanner(System.in);

       for (int i = 0; i < BROJ_ADRESA; i++) {
           System.out.println("Unesite "+ (i+1)+". adresu:");
           addresses[i] = unesiAdresu(sc);
       }

       for  (int i = 0; i < BROJ_ZAPOSLENIKA; i++) {
           System.out.println("Unesite "+ (i+1)+". zaposlenika:");
           employees[i] = unesiZaposlenika(sc,addresses);
       }

        for  (int i = 0; i < BROJ_DIREKTORA; i++) {
            System.out.println("Unesite "+ (i+1)+". direktora:");
            ceos[i] = unesiDirektora(sc,addresses);
        }

       for (int i = 0; i < BROJ_ODJELA; i++) {
           System.out.println("Unesite "+ (i+1)+" odjel");
           departments[i] = unesiOdjel(sc,employees);
       }

       Person[] persons = new Person[BROJ_DIREKTORA+BROJ_ZAPOSLENIKA];
       int index =0;
       for (Employee e : employees) {
           persons[index] = e;
           index++;
       }
       for (CEO ceo : ceos) {
           persons[index] = ceo;
           index++;
       }

       String[] odabirMinMax = {"MIN","MAX"};
       String unos = unesiOdabirSigurno("Odaberite zelite li ispisati zaposlenika sa " +
                       "najmanjom ili najvecom placom min/max",sc,odabirMinMax);
       Person minMaxSalary = Person.findSalary(persons,unos);
       if (minMaxSalary instanceof Payable p){
           System.out.println("Zaposlenik sa " + unos + " placom je: " + minMaxSalary.getFirstName() + " " + minMaxSalary.getLastName() + " a plaća iznosi:" + p.calculateSalary().getNeto());

       }else{
           System.out.println("nema osoba sa plaćom");
       }


    }


    private static Department unesiOdjel(Scanner sc, Employee[] employees) {
        String name;
        int velicinaPolja = 2;
        Employee[] departmentEmployees = new Employee[velicinaPolja];
        int brojOdabranihZaposlenikaUnutarOdjela = 0;
        String potvrda = "NE";
        int odabir;
        String[] odabirDaNe = {"DA", "NE"};

        name = unesiStringSigurno("Unesite department name: ", sc);

        if (employees.length != 0) {
            do {
                potvrda = unesiOdabirSigurno("Želite li dodati osobu u " +
                        "odjel? (DA/NE):",sc,odabirDaNe);

                if (potvrda.equals("DA")) {
                    for (int i = 0; i < employees.length; i++) {
                        System.out.println((i + 1) + ". " + employees[i].getFirstName()
                                + " " + employees[i].getLastName());
                    }
                    odabir = unesiBrojSigurno("Odaberite broj ispred osobe koju želite " +
                            "dodati u odjel: ", sc , employees.length);

                    departmentEmployees[brojOdabranihZaposlenikaUnutarOdjela] = employees[odabir - 1];
                    brojOdabranihZaposlenikaUnutarOdjela++;
                } else {
                    break;
                }
            } while (brojOdabranihZaposlenikaUnutarOdjela < velicinaPolja);
        } else {
            departmentEmployees = null;
        }
        return new Department(name, departmentEmployees);
    }


    private static Employee unesiZaposlenika (Scanner sc, Address[] addresses) {
        BigDecimal salary;
        String ime,prezime;
        Address address;
        Integer odabir;
        ime  = unesiStringSigurno("Unesite ime zaposlenika:",sc);
        prezime = unesiStringSigurno("Unesite prezime zaposlenika:",sc);
        System.out.println("Odaberite adresu zaposlenika:");
        if (addresses.length != 0) {
            for  (int i = 0; i < addresses.length; i++) {
                System.out.println((i+1) + ". " + addresses[i].toString());
            }
            odabir = unesiBrojSigurno("Odaberite broj ispred adrese: ", sc , addresses.length);
            address =  addresses[odabir - 1];
        }else{
            address = null;
        }
        salary = unesiPlacuSigurno("Unesite plaću zaposlenika:", sc);
        return new Employee(ime,prezime, address,new Salary.SalaryBuilder(SalaryType.BRUTO).setBruto1(new BigDecimal(2000)).build());
    }

    private static CEO unesiDirektora (Scanner sc, Address[] addresses) {
        BigDecimal salary;
        String ime,prezime;
        Address address;
        Integer odabir;
        ime  = unesiStringSigurno("Unesite ime zaposlenika:",sc);
        prezime = unesiStringSigurno("Unesite prezime zaposlenika:",sc);
        System.out.println("Odaberite adresu zaposlenika:");
        if (addresses.length != 0) {
            for  (int i = 0; i < addresses.length; i++) {
                System.out.println((i+1) + ". " + addresses[i].toString());
            }
            odabir = unesiBrojSigurno("Odaberite broj ispred adrese", sc, addresses.length);
            address =  addresses[odabir - 1];
        }else{
            address = null;
        }
        salary = unesiPlacuSigurno("Unesite plaću direktora:", sc);
        return new CEO(ime,prezime, address,new Salary.SalaryBuilder(SalaryType.BRUTO).setBruto1(new BigDecimal(2500)).build());
    }


    private static Address unesiAdresu(Scanner sc){
        String street;
        String houseNumber;
        String city;
        String postalCode;
        String country;

        street = unesiStringOpcionalno("Unesite ulicu zaposlenika:",sc);
        houseNumber = unesiStringOpcionalno("Unesite kucni broj zaposlenika:",sc);
        city = unesiStringOpcionalno("Unesite grad zaposlenika:",sc);
        postalCode = unesiStringOpcionalno("Unesite postanski broj zaposlenika:",sc);
        country = unesiStringOpcionalno("Unesite drzavu zaposlenika:",sc);

        return new Address.AddressBuilder().setCity(city).setPostalCode(postalCode).
                setCountry(country).setStreet(street).setHouseNumber(houseNumber).build();
    }

}
