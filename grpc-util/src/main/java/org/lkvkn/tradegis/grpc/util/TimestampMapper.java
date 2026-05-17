package org.lkvkn.tradegis.grpc.util;

import com.google.protobuf.Timestamp;

import java.time.OffsetDateTime;
import java.util.function.Function;

public class TimestampMapper implements Function<OffsetDateTime, Timestamp> {

    @Override
    public Timestamp apply(OffsetDateTime offsetDateTime) {
        if (offsetDateTime == null) return Timestamp.getDefaultInstance();
        return Timestamp.newBuilder()
                .setNanos(offsetDateTime.getNano())
                .setSeconds(offsetDateTime.getSecond())
                .build();
    }

}
