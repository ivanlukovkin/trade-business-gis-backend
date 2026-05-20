package com.github.iamlukovkin.tradebusinessgis.plot.spi.spring.jpa.repository;

import com.github.iamlukovkin.tradebusinessgis.plot.spi.spring.jpa.entity.PlotEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlotJpaRepository extends JpaRepository<PlotEntity, Long> {
    @Query(value = """
            SELECT p.*
            FROM plot p
            WHERE ST_Contains((
                    SELECT a.boundary
                    FROM administrative_unit a
                    WHERE a.id = :unitId),
                p.boundary)""",
            nativeQuery = true)
    List<PlotEntity> findByAdministrativeUnit(@Param("unitId") Long unitId);

    @Query(value = """
            SELECT DISTINCT p.size
            FROM plot p
            WHERE ST_Contains((
                    SELECT a.boundary
                    FROM administrative_unit a
                    WHERE a.id = :unitId),
                p.boundary)""",
            nativeQuery = true)
    List<Short> findPlotSizesOfAdministrativeUnit(@Param("unitId") Long unitId);
}
