package com.Personal.property.management.converter;

import com.Personal.property.management.dto.PropertyDto;
import com.Personal.property.management.entity.PropertyEntity;
import org.springframework.stereotype.Component;

@Component
public class PropertyConverter {

    public PropertyEntity convertDTOtoEntity(PropertyDto propertyDto)
    {
        PropertyEntity pe = new PropertyEntity();
//        pe.setId(propertyDto.getId());
        pe.setTitle(propertyDto.getTitle());
        pe.setDescription(propertyDto.getDescription());
        pe.setAddress(propertyDto.getAddress());
        pe.setPrice(propertyDto.getPrice());
        return pe;
    }

    public PropertyDto convertEntityToDTO(PropertyEntity propertyEntity)
    {
        PropertyDto propertyDto = new PropertyDto();
        propertyDto.setId(propertyEntity.getId());
        propertyDto.setAddress(propertyEntity.getAddress());
        propertyDto.setDescription(propertyEntity.getDescription());
        propertyDto.setTitle(propertyEntity.getTitle());
        propertyDto.setPrice(propertyEntity.getPrice());
        return propertyDto;
    }

}
