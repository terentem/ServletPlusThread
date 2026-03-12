package org.example.web.dto;

import org.example.domain.Inhabitant;

public record InhabitantDto(
        Inhabitant.GeneralInfo generalInfo
) {
}
