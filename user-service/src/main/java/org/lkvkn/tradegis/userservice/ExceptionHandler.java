package org.lkvkn.tradegis.userservice;

import io.grpc.Status;
import io.grpc.StatusException;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import org.jspecify.annotations.Nullable;
import org.springframework.grpc.server.exception.GrpcExceptionHandler;
import org.springframework.stereotype.Component;

@Component
public class ExceptionHandler implements GrpcExceptionHandler {

    @Override
    public @Nullable StatusException handleException(Throwable exception) {
        return Status
                .fromCode((switch (exception) {
                    case EntityExistsException ignored -> Status.ALREADY_EXISTS;
                    case EntityNotFoundException ignored -> Status.NOT_FOUND;
                    case NullPointerException ignored -> Status.INVALID_ARGUMENT;
                    default -> Status.INTERNAL;
                }).getCode())
                .withDescription(exception.getMessage())
                .withCause(exception.getCause())
                .asException();
    }

}
