package com.Personal.property.management.service.impl;

import com.Personal.property.management.converter.PropertyConverter;
import com.Personal.property.management.dto.PropertyDto;
import com.Personal.property.management.entity.PropertyEntity;
import com.Personal.property.management.repository.PropertyRepository;
import com.Personal.property.management.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PropertyServiceImpl implements PropertyService {

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private PropertyConverter propertyConverter;
    @Override
    public PropertyDto saveProperty(PropertyDto propertyDto) {

        PropertyEntity pe = propertyConverter.convertDTOtoEntity(propertyDto);
        pe = propertyRepository.save(pe);

        propertyDto = propertyConverter.convertEntityToDTO(pe);
        return propertyDto;
    }

    @Override
    public List<PropertyDto> getAllProperties() {
        List<PropertyEntity> listOfProps = (List<PropertyEntity>) propertyRepository.findAll();
        List<PropertyDto> propList = new ArrayList<>();
        for(PropertyEntity pe: listOfProps){
            PropertyDto dto = propertyConverter.convertEntityToDTO(pe);
            propList.add(dto);
        }
        return propList;
    }

    @Override
    public PropertyDto updateProperty(PropertyDto propertyDto, Long id) {
        Optional<PropertyEntity> optEn = propertyRepository.findById(id);
        PropertyDto dto=null;
        if(optEn.isPresent()){
            PropertyEntity pe = optEn.get();
            pe.setTitle(propertyDto.getTitle());
            pe.setDescription(propertyDto.getDescription());
            pe.setAddress(propertyDto.getAddress());
            pe.setPrice(propertyDto.getPrice());

            dto=propertyConverter.convertEntityToDTO(pe);
            propertyRepository.save(pe);
        }
        return dto;
    }

    @Override
    public PropertyDto updatePropertyDescription(PropertyDto propertyDto, Long id) {
        Optional<PropertyEntity> optEn = propertyRepository.findById(id);
        PropertyDto dto = null;
        if(optEn.isPresent())
        {
            PropertyEntity pe = optEn.get();
            pe.setDescription(propertyDto.getDescription());
            propertyRepository.save(pe);
            dto = propertyConverter.convertEntityToDTO(pe);
        }
        return dto;
    }

    @Override
    public PropertyDto updatePropertyPrice(PropertyDto propertyDto, Long propertyId) {
        PropertyDto dto = null;
        Optional<PropertyEntity> optEn = propertyRepository.findById(propertyId);
        if(optEn.isPresent()){
            PropertyEntity pe = optEn.get();
            pe.setPrice(propertyDto.getPrice());
            propertyRepository.save(pe);
            dto = propertyConverter.convertEntityToDTO(pe);
        }
        return dto;
    }

    @Override
    public void deleteProperty(Long propertyId) {
        propertyRepository.deleteById(propertyId);
    }
}
