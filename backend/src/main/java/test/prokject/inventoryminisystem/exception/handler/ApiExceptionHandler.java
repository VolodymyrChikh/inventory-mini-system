package test.prokject.inventoryminisystem.exception.handler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import test.prokject.inventoryminisystem.dto.ErrorDetail;
import test.prokject.inventoryminisystem.exception.ProductNotFoundException;
import test.prokject.inventoryminisystem.mapper.ErrorDetailMapper;

import java.net.URI;
import java.util.List;

@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class ApiExceptionHandler {

    private final ErrorDetailMapper errorDetailMapper;

    @ExceptionHandler(ProductNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ProblemDetail handleGroupNotFound(ProductNotFoundException ex, WebRequest request) {
        return getProblemDetail(
                HttpStatus.NOT_FOUND,
                URI.create("about:blank"),
                "Product is not found",
                URI.create(((ServletWebRequest) request).getRequest().getRequestURI()),
                List.of(errorDetailMapper.from(ex))
        );
    }

    private ProblemDetail getProblemDetail(HttpStatus httpStatus, URI type, String title, URI instance,
                                           List<ErrorDetail> details) {
        ProblemDetail problemDetail = ProblemDetail.forStatus(httpStatus);
        problemDetail.setType(type);
        problemDetail.setTitle(title);
        problemDetail.setInstance(instance);
        if (!details.isEmpty()) {
            problemDetail.setDetail(details.getFirst().message());
        }
        problemDetail.setProperty("errors", details);
        return problemDetail;
    }
}
