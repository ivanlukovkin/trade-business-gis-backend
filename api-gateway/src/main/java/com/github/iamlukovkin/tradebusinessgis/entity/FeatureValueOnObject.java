package com.github.iamlukovkin.tradebusinessgis.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.github.iamlukovkin.tradebusinessgis.entity.keys.FeatureValueOnObjectKey;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "feature_value_on_object")
public class FeatureValueOnObject {

    @EmbeddedId
    private FeatureValueOnObjectKey featureInH3Key;

    @Column(name = "feature_measurement")
    private Float featureMeasurement;

    @MapsId("mapObjectId")
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "map_object_id")
    @JsonBackReference
    private ObjectOnMap objectOnMap;

}