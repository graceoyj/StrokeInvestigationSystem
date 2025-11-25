import stroke.*;

import javax.swing.*;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Patient> patients = new ArrayList<>();

        try {
            Patient p1 = new Patient("Daphne Von Oram", 62,
                    new URL("https://martinh.netfirms.com/BIOE60010/DaphneVonOram.jpg"));
            p1.addExamination(new MRIExam(LocalDate.of(2023, 9, 14),
                    new URL("https://martinh.netfirms.com/BIOE60010/mri1.jpg"), 2));
            p1.addExamination(new BPExam(LocalDate.of(2023, 9, 15),
                    130, 70, DurationType.ST));
            patients.add(p1);

            Patient p2 = new Patient("Sebastian Compton", 31,
                    new URL("https://martinh.netfirms.com/BIOE60010/SebastianCompton.jpg"));
            p2.addExamination(new MRIExam(LocalDate.of(2023, 11, 19),
                    new URL("https://martinh.netfirms.com/BIOE60010/mri2.jpg"), 4));
            p2.addExamination(new BPExam(LocalDate.of(2023, 11, 20),
                    150, 80, DurationType.VST));
            patients.add(p2);

        } catch (Exception e) {
            System.out.println("Error loading URLs.");
        }

        // Admin log
        System.out.println("--- TECHNICAL LOG ---");
        for (Patient p : patients) {
            System.out.println("Patient: " + p.getName());
            for (Examination ex : p.getExaminations())
                System.out.println("  " + ex.getTechnicalLog());
        }

        // UI
        SwingUtilities.invokeLater(() -> new MainUI(patients));
    }
}
