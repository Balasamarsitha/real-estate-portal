package com.example.converter;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

@FacesConverter("categoryConverter")
public class CategoryConverter implements Converter<String> {

    private static final String[] categories = { "Residential", "Commercial", "Industrial" };

    @Override
    public String getAsObject(FacesContext context, UIComponent component, String value) {
        for (String category : categories) {
            if (category.equals(value)) {
                return category;
            }
        }
        return null;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, String value) {
        return value;
    }
}
