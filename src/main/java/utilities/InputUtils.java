package utilities;

import exceptions.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.Scanner;



public class InputUtils {

    private static final Logger log = LoggerFactory.getLogger(InputUtils.class);


    /**
     * Pokušava unijeti broj jedanput i baca checked iznimku ako unos nije valjan.
     * @param poruka koja se ispisuje korisniku prije unosa broja
     * @param sc koristi se za unos preko tipkovnice Scanner
     * @return vraća bilo kakav Integer
     * @throws NotNumberInputException u slučaju kada unos nije moguće pretvoriti u Integer
     */
    public static Integer unesiBroj (String poruka, Scanner sc)throws NotNumberInputException {
        log.trace("Metoda unesiBroj() pozvana");
        System.out.print(poruka + " ");
        try {
            log.debug("Pokušaj parsiranja korisničkog unosa u broj");
            Integer broj = Integer.parseInt(sc.nextLine());
            log.info("Korisnik je unio broj: "  + broj);
            return broj;
        }catch(NumberFormatException e){
            log.warn("Korisnik nije unio broj: " + e.getMessage());
            throw new NotNumberInputException("Niste unijeli broj! ", e);
        }
    }


    /**
     * Traži od korisnika unos broja sve dok ne unese ispravnu vrijednost.
     * Ne baca iznimku — sama metoda rukuje ponavljanjem i obavještavanjem korisnika.
     *
     * @param poruka koja se ispisuje korisniku prije unosa broja
     * @param sc koristi se za prosljeđivanje metodi unesiBroj
     * @param velicinaPolja predstavlja najveći dopušteni broj
     * @return vraća Integer koji mora biti unutar raspona
     */
    public static Integer unesiBrojSigurno(String poruka,Scanner sc, Integer velicinaPolja){
        Integer broj;
        while(true){
            try{
                log.debug("Pozivanje metode unesiBroj.");
                broj = unesiBroj(poruka,sc);
                log.debug("Pozivanje metode brojUnutarRaspona.");
                brojUnutarRaspona(broj,velicinaPolja);
                break;
            }catch(NotNumberInputException e){
                System.out.println(e.getMessage());
                log.error("Neispravan unos broja: {}", e.getMessage());
            }catch(RuntimeException e){
                switch (e){
                    case NumberTooBigException ex -> {
                        System.out.println(ex.getMessage());
                    }case  NumberMustHavePositiveValueException ex -> {
                        System.out.println(ex.getMessage());
                    }default -> {
                        System.out.println("Dogodila se neočekivana greška: " + e.getMessage());
                        log.error("Nepoznata RuntimeException iznimka: {}", e.getMessage());
                    }
                }
            }
        }
        return broj;
    }

    /**
     * Provjerava nalazi li se uneseni broj unutar dopuštenog raspona.
     *
     * @param unos Integer za koji se provjerava da li je unutar raspona
     * @param velicinaPolja Integer koji ograničava raspon
     * @throws NumberTooBigException ako je broj veći od {@code velicinaPolja}
     * @throws NumberMustHavePositiveValueException ako je broj manji od 1
     */
    public static void brojUnutarRaspona(Integer unos, Integer velicinaPolja)
    throws NumberTooBigException, NumberMustHavePositiveValueException {
        if (unos < 1 ){
            log.warn("Uneseni broj je negativan ili 0: {}", unos);
            throw new NumberMustHavePositiveValueException("Broj mora biti pozitivne vrijednosti!");
        }else if (unos > velicinaPolja){
            log.warn("Uneseni broj je preveliki: {} najveći dozvoljeni je {}",unos,velicinaPolja);
            throw new NumberTooBigException("Broj je preveliki!");
        }
    }

    /**
     * Traži od korisnika unos plaće sve dok ne unese ispravno
     * @param poruka ispisuje se korisniku prije unosa
     * @param sc Scanner, služi za input
     * @return vraća BigDecimal za plaću
     */
    public static BigDecimal unesiPlacuSigurno(String poruka, Scanner sc) {
        BigDecimal iznos;
        String unos;
        while (true) {
            try {
                System.out.println(poruka + " ");
                log.debug("Pokušaj parsiranja korisničkog unosa plaće.");
                unos = sc.nextLine();

                try {
                    iznos = new BigDecimal(unos);
                } catch (NumberFormatException e) {
                    log.error("Korisnik nije unio broj: {}", e.getMessage());
                    throw new NotNumberInputException("Niste unijeli brojčanu vrijednost za plaću!", e);
                }

                if (iznos.compareTo(BigDecimal.ZERO) <= 0) {
                    throw new NumberMustHavePositiveValueException("Plaća mora biti pozitivna vrijednost!");
                }

                log.info("Korisnik je unio plaću: {}", iznos);
                break;

            } catch (NotNumberInputException e) {
                System.out.println(e.getMessage());
                log.error("Neispravan unos plaće: {}", e.getMessage());
            } catch (RuntimeException e) {
                if (e instanceof NumberMustHavePositiveValueException ex) {
                    System.out.println(ex.getMessage());
                    log.warn("Unesena plaća je negativna ili nula: {}", ex.getMessage());
                    log.debug("Ponovni pokušaj unosa");
                } else {
                    System.out.println("Dogodila se neočekivana greška: " + e.getMessage());
                    log.error("Nepoznata RuntimeException iznimka: {}", e.getMessage());
                    log.debug("Ponovni pokušaj unosa");
                }
            }
        }

        return iznos;
    }

    /**
     * Provjerava da li je unešeni string prazan
     * @param poruka poruka koja se ispisuje korisniku prije unosa stringa
     * @param sc Scanner za input
     * @return vraća String koji je korisnik unio
     * @throws StringMustNotBeEmptyException baca se ako je String prazan
     */
    public static String unesiString(String poruka, Scanner sc) throws StringMustNotBeEmptyException {
        String unos;
        System.out.println(poruka + " ");
        unos = sc.nextLine();
        if (unos.isEmpty()){
            log.error("Unešeni string je prazan.");
            throw new StringMustNotBeEmptyException("Unos ne smije biti prazan!");
        }
        log.info("Unešeni String je: {}", unos);
        return unos;
    }


    /**
     *  Tjera korisnika da unosi String sve dok nije prazan
     * @param poruka poruka koja se prosljeđuje metodi unesiString
     * @param sc Scanner za unos od korisnika
     * @return Vraća String sigurno
     */
    public static String unesiStringSigurno(String poruka, Scanner sc) {
        String unos;
        while(true) {
            try {
                unos = unesiString(poruka,sc);
                break;
            }catch (StringMustNotBeEmptyException e){
                log.debug("Ponovni pokušaj unosa");
                System.out.println(e.getMessage());
            }
        }
        return unos;
    }

    /**
     * Provjerava da li je unos jednak nekom od choices
     * @param poruka poruka koja se prosljeđuje metodi unesiStringSigurno
     * @param sc Scanner za unos od korisnika
     * @param choices polje Stringova koji predstavljaju moguće odabire
     * @return vraća string samo u slučaju da je pravilno unešen odabir
     * @throws InvalidChoiceException u slučaju da unos ne odgovara nijednom odabiru
     */
    public static String unesiOdabir(String poruka, Scanner sc, String[] choices)throws InvalidChoiceException {
        String unos;
        unos = unesiStringSigurno(poruka,sc);
        unos = unos.trim().toUpperCase();
        log.info("Provjerava da li je unos jednak ponuđenom odabiru");

        for (String choice : choices) {
            if ((choice.trim().toUpperCase()).equals(unos)) {
                log.info("Korisnik je uspješno odabrao: {}", unos);
                return unos;
            }
        }
        throw new InvalidChoiceException("Unos mora odgovarati nekom odabiru!");
    }

    /**
     * Tjera korisnika da unesi odabir sve dok unese ispravno
     * @param poruka prosljeđuje se metodi unesiOdabir
     * @param sc Scanner za unos od korisnika
     * @param choices polje Stringova koji predstavljaju moguće odabire
     * @return vraća neki od odabira
     */
    public static String unesiOdabirSigurno (String poruka, Scanner sc, String[] choices){
        String unos;
        while(true){
            try{
                unos = unesiOdabir(poruka, sc, choices);
                break;
            }catch (InvalidChoiceException e){
                System.out.println(e.getMessage());
            }
        }
        return unos;
    }

    /**
     * Metoda koju će koristiti address builder gdje mi smije ostati prazan string
     * @param poruka Ispisuje se prije svakog unosa
     * @param sc Scanner za unos od korisnika
     * @return vraca null ili uneseni string
     */
    public static String unesiStringOpcionalno(String poruka, Scanner sc) {
        System.out.print(poruka + " ");
        String unos = sc.nextLine();
        if (unos.isEmpty()) {
            log.warn("Korisnik je preskočio unos za: {}", poruka);
            return null;
        } else {
            log.info("Unešeni String: {}", unos);
            return unos;
        }
    }
}

