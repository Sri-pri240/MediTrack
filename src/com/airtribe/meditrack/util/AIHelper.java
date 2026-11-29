package com.airtribe.meditrack.util;

import com.airtribe.meditrack.entity.Specialization;
import java.time.LocalDateTime;
import java.util.List;

public class AIHelper {
    public static Specialization recommendSpecialization(String symptom) {
        String s = symptom.toLowerCase();
        if (s.contains("heart") || s.contains("chest") || s.contains("bp")) {
            return Specialization.CARDIOLOGY;
        } else if (s.contains("skin") || s.contains("rash") || s.contains("acne")) {
            return Specialization.DERMATOLOGY;
        } else if (s.contains("bone") || s.contains("fracture") || s.contains("joint")) {
            return Specialization.ORTHOPEDICS;
        } else if (s.contains("headache") || s.contains("nerve") || s.contains("migraine")) {
            return Specialization.NEUROLOGY;
        } else if (s.contains("child") || s.contains("baby") || s.contains("kid")) {
            return Specialization.PEDIATRICS;
        }
        return Specialization.GENERAL_MEDICINE;
    }

    public static List<LocalDateTime> suggestSlots() {
        LocalDateTime tomorrow = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
        return List.of(tomorrow, tomorrow.plusHours(2), tomorrow.plusHours(5));
    }
}
