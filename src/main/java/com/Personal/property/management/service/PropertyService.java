package com.Personal.property.management.service;

import com.Personal.property.management.dto.PropertyDto;
import com.fasterxml.jackson.databind.annotation.JsonAppend;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface PropertyService {

    PropertyDto saveProperty(PropertyDto propertyDto);

    List<PropertyDto> getAllProperties();

    PropertyDto updateProperty(PropertyDto propertyDto,Long id);

    PropertyDto updatePropertyDescription(@RequestBody PropertyDto propertyDto, @PathVariable Long id);
    PropertyDto updatePropertyPrice(@RequestBody PropertyDto propertyDto, @PathVariable Long propertyId);
    void deleteProperty(@PathVariable Long propertyId);
}
