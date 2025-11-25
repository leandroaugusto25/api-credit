package br.com.infuse.api.credit.exception.model;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "Response", description = "Objeto de resposta para as exceções")
public class Response<T> {

    private T data;

    @Schema(description = "informações do erro")
    private ResponseError error;

    @Schema(description = "Data e hora do erro")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy hh:mm:ss")
    private final LocalDateTime timestamp = LocalDateTime.now();

    public void addDataResponse(T data) {
        setData(data);
    }

    public void addErrorMsgToResponse(String messageError, HttpStatus httpStatus) {
        setError(new ResponseError(messageError, httpStatus.getReasonPhrase(), httpStatus.value()));
    }

    public void addErrorsObjectInvalidToResponse(String messageError, List<ObjectInvalidResponse> objectInvalidResponses, HttpStatusCode statusCode) {
        setError(new ResponseError(messageError, objectInvalidResponses, HttpStatus.valueOf(statusCode.value()).getReasonPhrase(), statusCode.value()));
    }
}
