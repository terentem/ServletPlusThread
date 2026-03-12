package org.example.domain;

import java.util.List;

public record Inhabitant(
        String registrationDate,
        String passportId,

        GeneralInfo generalInfo,
        AdditionalInfo additionalInfo,
        String responsiblePerson,
        List<Vaccine> vaccinationInfo) {

    public Inhabitant {
        vaccinationInfo = List.copyOf(vaccinationInfo);//щоб зробити "vaccinationInfo" immutable
    }

    public record GeneralInfo(
            String type,
            String gender,
            String name,
            String breed,
            String color,
            String chipCode
    ) {
    }

    public record AdditionalInfo(
            String favoriteMeal,
            String temperament
    ) {
    }

    public record Vaccine(
            String type,
            String date
    ) {
    }
}
