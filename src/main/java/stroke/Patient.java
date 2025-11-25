package stroke;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class Patient {

    private final String name;
    private final int age;
    private final URL pictureUrl;
    private final List<Examination> examinations = new ArrayList<>();

    public Patient(String name, int age, URL pictureUrl) {
        this.name = name;
        this.age = age;
        this.pictureUrl = pictureUrl;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public URL getPictureUrl() {
        return pictureUrl;
    }

    public void addExamination(Examination e) {
        examinations.add(e);
    }

    public List<Examination> getExaminations() {
        return examinations;
    }
}
