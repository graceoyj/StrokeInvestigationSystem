package stroke;

import java.time.LocalDate;

public class BPExam extends Examination {

    private final int systolic;
    private final int diastolic;
    private final DurationType duration;

    public BPExam(LocalDate date, int systolic, int diastolic, DurationType duration) {
        super(date);
        this.systolic = systolic;
        this.diastolic = diastolic;
        this.duration = duration;
    }

    @Override
    public String getDetails() {
        return "BP: " + systolic + "/" + diastolic + " mmHg (" + duration + ")";
    }
}
