package com.github.iamlukovkin.tradebusinessgis.entity.keys;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeatureValueOnObjectKey implements Serializable {

    @Column(name = "feature_id")
    private Long featureId;

    @Column(name = "map_object_id")
    private Long mapObjectId;

    @Column(name = "date_of")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime dateOf;
}
