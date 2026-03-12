package org.example.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.domain.Inhabitant;
import org.example.web.dto.InhabitantDto;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

public class Deserialiser {
    private final ObjectMapper objMapper;

    public Deserialiser(ObjectMapper objMapper) {
        this.objMapper = objMapper;
    }

    public List<Inhabitant> toListInhabitant() {
        return Optional.ofNullable(getClass().getClassLoader().getResourceAsStream("compoundInhabitants.json"))
                .map(this::toMapFromStreamToInhabitant)
                .orElseThrow(() -> new RuntimeException("There is no such file"));
    }

    private List<Inhabitant> toMapFromStreamToInhabitant(InputStream stream) {
        try (stream) {
            return objMapper.readValue(stream, new TypeReference<List<Inhabitant>>() {
            });
        } catch (Exception e) {
            throw new RuntimeException("Mapping error", e);
        }
    }
}
