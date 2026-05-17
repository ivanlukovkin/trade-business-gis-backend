package org.lkvkn.tradegis.userservice;


import lombok.RequiredArgsConstructor;
import org.lkvkn.tradegis.proto.product.AllProductsRequest;
import org.lkvkn.tradegis.proto.product.ProductResponse;
import org.lkvkn.tradegis.proto.product.ProductServiceGrpc;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceClient {
    private final ProductServiceGrpc.ProductServiceBlockingStub stub;

    public Iterator<ProductResponse> findProductsByIds(List<Long> ids) {
        return stub.getAllById(AllProductsRequest.newBuilder()
                .addAllIds(ids)
                .build());
    }
}
