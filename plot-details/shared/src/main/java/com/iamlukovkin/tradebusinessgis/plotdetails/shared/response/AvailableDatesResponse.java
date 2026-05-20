package com.iamlukovkin.tradebusinessgis.plotdetails.shared.response;

import java.time.LocalDate;
import java.util.Set;

public record AvailableDatesResponse(Set<LocalDate> dates) {
}
