package br.com.infuse.api.credit.exception.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Objeto com as informações da exceção")
public class ResponseError {

    @Schema(description = "Mensagem do erro", example = "Preenchimento inválido do formulário")
    private String message;

    @Schema(description = "Campos inválidos de um formulário", example = "O campo CPF é inválido")
    private List<ObjectInvalidResponse> invalidFields;

    @Schema(description = "Descrição do status HTTP", example = "Bad Request")
    private String status;

    @Schema(description = "Código do erro", example = "400")
    private int code;

    public ResponseError(String messageError, String httpStatus, int code) {
        this.message = messageError;
        this.status = httpStatus;
        this.code = code;
    }
}