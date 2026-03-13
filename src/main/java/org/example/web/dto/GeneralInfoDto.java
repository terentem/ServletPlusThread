package org.example.web.dto;

import org.example.domain.Inhabitant;

public record GeneralInfoDto(
        Inhabitant.GeneralInfo generalInfo
) {
}
