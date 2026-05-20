package com.github.iamlukovkin.tradebusinessgis.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class SelectedObjectsRequest {

    @JsonProperty("date_of")
    private LocalDate dateOf;

    @JsonProperty("objects")
    private List<Long> selectedMapObjectIds = new ArrayList<>();
    
}
