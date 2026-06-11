package test.prokject.inventoryminisystem.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import test.prokject.inventoryminisystem.dto.ErrorDetail;
import test.prokject.inventoryminisystem.exception.ProductNotFoundException;

@Mapper(
        componentModel = "spring"
)
public interface ErrorDetailMapper {

    @Mapping(target = "cause", expression = "java(String.valueOf(ex.getProductId()))")
    @Mapping(target = "message", expression = "java(ex.getMessage())")
    ErrorDetail from(ProductNotFoundException ex);
}
