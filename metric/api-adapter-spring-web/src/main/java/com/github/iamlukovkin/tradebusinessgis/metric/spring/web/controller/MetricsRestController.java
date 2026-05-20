package com.github.iamlukovkin.tradebusinessgis.metric.spring.web.controller;

import com.github.iamlukovkin.tradebusinessgis.metric.shared.domain.Metric;
import com.github.iamlukovkin.tradebusinessgis.metric.spring.web.client.MetricServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("metric")
@RequiredArgsConstructor
public class MetricsRestController {

    private final MetricServiceClient metricServiceClient;

    @GetMapping("{id}")
    public ResponseEntity<Metric> findById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(metricServiceClient.findById(id));
    }

    @GetMapping("/of-category/{id}")
    public ResponseEntity<List<Metric>> findMetricsByCategory(
            @PathVariable("id") Long categoryId) {
        return ResponseEntity.ok(metricServiceClient.findMetricsByCategory(categoryId));
    }
}
