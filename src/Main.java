import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        prodejceMrkve prodejce1 = new prodejceMrkve();
        prodejceMrkve prodejce2 = new prodejceMrkve();

        prodejce1.setName("Honza");
        prodejce1.setDateOfBirth(LocalDate.of(2001, 9, 24));
        prodejce1.setContracts(3);
        prodejce1.setCarrotsSold(6.3);
        prodejce1.setSenior(false);

        prodejce2.setName("Adam");
        prodejce1.setDateOfBirth(LocalDate.of(1992, 5, 15));
        prodejce1.setContracts(7);
        prodejce1.setCarrotsSold(16.7);
        prodejce1.setSenior(true);

        System.out.println("Jmena prodejcu: " + prodejce1.getName() + ", " + prodejce2.getName());
    }
}