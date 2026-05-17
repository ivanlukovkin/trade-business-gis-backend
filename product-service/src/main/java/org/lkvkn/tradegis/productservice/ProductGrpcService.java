package org.lkvkn.tradegis.productservice;

import com.google.protobuf.Empty;
import com.google.protobuf.Int64Value;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.lkvkn.tradegis.proto.product.AllProductsRequest;
import org.lkvkn.tradegis.proto.product.ProductResponse;
import org.lkvkn.tradegis.proto.product.ProductServiceGrpc;
import org.springframework.grpc.server.service.GrpcService;

@Slf4j
@GrpcService
@RequiredArgsConstructor
public class ProductGrpcService extends ProductServiceGrpc.ProductServiceImplBase {

    private final ProductService productService;
    private final ProductCategoryEntityService categoryEntityService;

    @Override
    public void getAll(Empty request, StreamObserver<ProductResponse> responseObserver) {
        productService.findAll()
                .forEach(product -> responseObserver.onNext(getResponse(product)));
        responseObserver.onCompleted();
    }

    @Override
    public void getAllById(AllProductsRequest request, StreamObserver<ProductResponse> responseObserver) {
        productService.findAll(request.getIdsList())
                .forEach(product -> responseObserver.onNext(getResponse(product)));
        responseObserver.onCompleted();
    }

    @Override
    public void getById(Int64Value request, StreamObserver<ProductResponse> responseObserver) {
        responseObserver.onNext(getResponse(productService.findById(request.getValue())));
        responseObserver.onCompleted();
    }

    @Override
    public void getPredefined(Empty request, StreamObserver<ProductResponse> responseObserver) {
        productService.findPredefined()
                .forEach(product -> responseObserver.onNext(getResponse(product)));
        responseObserver.onCompleted();
    }

    @Override
    public void getNotPredefined(Empty request, StreamObserver<ProductResponse> responseObserver) {
        productService.findNotPredefined()
                .forEach(product -> responseObserver.onNext(getResponse(product)));
        responseObserver.onCompleted();
    }

    private ProductResponse getResponse(Product product) {
        ProductResponse.Builder builder = ProductResponse.newBuilder()
                .setId(product.getId())
                .setIsPredefined(product.getIsPredefined())
                .setCategory(categoryEntityService.getResponse(product.getCategory()));
        builder.putAllDescriptions(product.getDescriptions());
        builder.putAllLocatedNames(product.getLocatedNames());
        return builder.build();
    }
}
