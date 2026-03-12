package org.example.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.domain.Inhabitant;
import org.example.mapper.InhabitantMapper;
import org.example.repository.Deserialiser;
import org.example.web.dto.InhabitantDto;

import java.util.List;

public class InhabitantService {
    protected final ObjectMapper objMapper;

    public InhabitantService (ObjectMapper objMapper){
        this.objMapper=objMapper;
    }

    public List<InhabitantDto> createInhabitantResponse (){
        Deserialiser des = new Deserialiser(objMapper);
        List<Inhabitant> list = des.toListInhabitant();
        return list.stream()
                .map(InhabitantMapper.INSTANCE::toResponseDto)
                .toList();
    }
}

