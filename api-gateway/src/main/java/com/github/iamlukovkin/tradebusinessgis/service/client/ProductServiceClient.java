package com.github.iamlukovkin.tradebusinessgis.service.client;

import com.google.protobuf.Empty;
import com.google.protobuf.Int64Value;
import lombok.RequiredArgsConstructor;
import com.github.iamlukovkin.tradebusinessgis.mapper.ProductCategoryModelMapper;
import com.github.iamlukovkin.tradebusinessgis.model.ProductModel;
import com.github.iamlukovkin.tradebusinessgis.service.ProductService;
import org.lkvkn.tradegis.proto.product.ProductResponse;
import org.lkvkn.tradegis.proto.product.ProductServiceGrpc;
import org.springframework.stereotype.Service;

import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Function;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class ProductServiceClient implements ProductService {

    private final ProductServiceGrpc.ProductServiceBlockingStub stub;
    private final ProductCategoryModelMapper categoryModelMapper;

    @Override
    public List<ProductModel> getAllProducts() {
        return iterateByStubCalling(stub::getAll);
    }

    @Override
    public ProductModel getProductById(Long id) {
        return getResponse(stub.getById(Int64Value.of(id)));
    }

    @Override
    public List<ProductModel> getPredefinedProducts() {
        return iterateByStubCalling(stub::getPredefined);
    }

    @Override
    public List<ProductModel> getNotPredefinedProducts() {
        return iterateByStubCalling(stub::getNotPredefined);
    }

    public ProductModel getResponse(ProductResponse response) {
        return ProductModel.builder()
                .id(response.getId())
                .locatedNames(response.getLocatedNamesMap())
                .descriptions(response.getDescriptionsMap())
                .category(categoryModelMapper.apply(response.getCategory()))
                .build();
    }

    public List<ProductModel> iterateByStubCalling(Function<Empty, Iterator<ProductResponse>> iteratorSupplier) {
        return StreamSupport.stream(
                        Spliterators.spliteratorUnknownSize(
                                iteratorSupplier.apply(Empty.getDefaultInstance()),
                                Spliterator.DISTINCT),
                        false)
                .map(this::getResponse)
                .toList();
    }
}
