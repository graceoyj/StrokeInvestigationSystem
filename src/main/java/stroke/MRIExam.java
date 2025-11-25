package stroke;

import java.net.URL;
import java.time.LocalDate;

public class MRIExam extends Examination {

    private final URL imageUrl;
    private final double fieldStrengthTesla;

    public MRIExam(LocalDate date, URL imageUrl, double fieldStrengthTesla) {
        super(date);
        this.imageUrl = imageUrl;
        this.fieldStrengthTesla = fieldStrengthTesla;
    }

    public URL getImageUrl() {
        return imageUrl;
    }

    @Override
    public String getDetails() {
        return "MRI (" + fieldStrengthTesla + "T), ImageURL=" + imageUrl;
    }
}
