package com.github.iamlukovkin.tradebusinessgis.plot.api.spring.grpc;

import com.github.iamlukovkin.tradebusinessgis.plot.api.PlotServicePort;
import com.github.iamlukovkin.tradebusinessgis.plot.api.grpc.DistinctPlotSizesResponse;
import com.github.iamlukovkin.tradebusinessgis.plot.api.grpc.PlotByAdministrativeUnitRequest;
import com.github.iamlukovkin.tradebusinessgis.plot.api.grpc.PlotServiceGrpc;
import com.github.iamlukovkin.tradebusinessgis.plot.api.grpc.presentation.PlotMessage;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
@RequiredArgsConstructor
public class GrpcPlotServicePort extends PlotServiceGrpc.PlotServiceImplBase {
    private final PlotServicePort servicePort;

    @Override
    public void getByAdministrativeUnit(PlotByAdministrativeUnitRequest request, StreamObserver<PlotMessage> responseObserver) {
        servicePort.findByAdministrativeUnit(request.getAdministrativeUnitId())
                .forEach(plot -> responseObserver.onNext(PlotMessage.newBuilder()
                        .setId(plot.id())
                        .setSize(plot.size())
                        .setBoundaryWkt(plot.boundaryWkt())
                        .setCenterWkt(plot.centerWkt())
                        .build()));
        responseObserver.onCompleted();
    }

    @Override
    public void findPlotSizesOfAdministrativeUnit(PlotByAdministrativeUnitRequest request, StreamObserver<DistinctPlotSizesResponse> responseObserver) {
        responseObserver.onNext(DistinctPlotSizesResponse.newBuilder()
                .addAllSizes(servicePort.findPlotSizesOfAdministrativeUnit(
                                request.getAdministrativeUnitId())
                        .stream()
                        .map(Integer::valueOf)
                        .toList())
                .build());
        responseObserver.onCompleted();
    }
}
