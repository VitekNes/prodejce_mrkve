import java.time.LocalDate;

public class prodejceMrkve {
    private String name;
    private LocalDate dateOfBirth;
    private int contracts;
    private double carrotsSold;
    private boolean senior;

    public String getName() {
        return name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getContracts() {
        return contracts;
    }

    public void setContracts(int contracts) {
        this.contracts = contracts;
    }

    public double getCarrotsSold() {
        return carrotsSold;
    }

    public void setCarrotsSold(double carrotsSold) {
        this.carrotsSold = carrotsSold;
    }

    public boolean isSenior() {
        return senior;
    }

    public void setSenior(boolean senior) {
        this.senior = senior;
    }
}
