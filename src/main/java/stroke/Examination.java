package stroke;

import java.time.LocalDate;

public abstract class Examination {
    private final LocalDate date;

    public Examination(LocalDate date) {
        this.date = date;
    }

    public LocalDate getDate() {
        return date;
    }

    public abstract String getDetails();

    public String getTechnicalLog() {
        return date.toString() + " - " + getDetails();
    }
}
