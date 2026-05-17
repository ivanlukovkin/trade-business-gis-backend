package org.lkvkn.tradegis.grpc.util;

import java.util.function.Function;

public interface LocalisedMapper<T, M> extends Function<T, M> {
    M applyLocalised(T entity, String locale);
}
