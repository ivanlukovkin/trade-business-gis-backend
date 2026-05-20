package com.github.iamlukovkin.tradebusinessgis.core.domain;

import java.time.OffsetDateTime;

public interface Auditable {
    OffsetDateTime getCreatedAt();
    OffsetDateTime getUpdatedAt();
}
