package br.com.infuse.api.credit.exception;

import java.nio.file.AccessDeniedException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.server.ServerErrorException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import br.com.infuse.api.credit.exception.model.ObjectInvalidResponse;
import br.com.infuse.api.credit.exception.model.Response;

@ControllerAdvice
@RestControllerAdvice
public class ApiExceptionHandler<T> extends ResponseEntityExceptionHandler {
	
    private final MessageSource messageSource;

    ApiExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler(value = {BusinessException.class})
    @ResponseStatus(HttpStatus.CONFLICT)
    protected ResponseEntity<Response<T>> handleBusinessException(BusinessException businessException) {
        Response<T> response = new Response<>();
        response.addErrorMsgToResponse(businessException.getMessage(), HttpStatus.CONFLICT);
        return buildResponseEntity(response, HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(value = {NotFoundException.class})
    @ResponseStatus(HttpStatus.NOT_FOUND)
    protected ResponseEntity<Response<T>> handleNotFoundException(NotFoundException notFoundException) {
        Response<T> response = new Response<>();
        response.addErrorMsgToResponse(notFoundException.getMessage(), HttpStatus.NOT_FOUND);
        return buildResponseEntity(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(value = { HttpClientErrorException.Conflict.class })
    protected ResponseEntity<Response<T>> handleConflictException(HttpClientErrorException exception) {
        Response<T> response = new Response<>();
        response.addErrorMsgToResponse(exception.getLocalizedMessage(), HttpStatus.CONFLICT);
        return buildResponseEntity(response, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(value = { HttpClientErrorException.TooManyRequests.class })
    protected ResponseEntity<Response<T>> handleTooManyRequestException(HttpClientErrorException exception) {
        Response<T> response = new Response<>();
        response.addErrorMsgToResponse(exception.getLocalizedMessage(), HttpStatus.TOO_MANY_REQUESTS);
        return buildResponseEntity(response, HttpStatus.TOO_MANY_REQUESTS);
    }

    @ExceptionHandler(value = { ServerErrorException.class })
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    protected ResponseEntity<Response<T>> handleInternalServerErrorException(ServerErrorException exception) {
        Response<T> response = new Response<>();
        response.addErrorMsgToResponse(exception.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        return buildResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    @ExceptionHandler(HttpClientErrorException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Response<T>> handleHttpClientErrorException(HttpClientErrorException ex, WebRequest request) {
    	Response<T> response = new Response<>();
    	response.addErrorMsgToResponse(ex.getLocalizedMessage(), HttpStatus.BAD_REQUEST);
    	return buildResponseEntity(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(SQLException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<Response<T>> handleSQLException(SQLException ex, WebRequest request) {
    	Response<T> response = new Response<>();
    	response.addErrorMsgToResponse(ex.getLocalizedMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    	return buildResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ResponseEntity<Response<T>> handleAccessDeniedException(AccessDeniedException ex, WebRequest request) {
        Response<T> response = new Response<>();
        response.addErrorMsgToResponse("Acesso negado: " + ex.getMessage(), HttpStatus.FORBIDDEN);
        return buildResponseEntity(response, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<Response<T>> handleGenericException(Exception ex, WebRequest request) {
        Response<T> response = new Response<>();
        response.addErrorMsgToResponse("Ocorreu um erro inesperado no servidor. " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        return buildResponseEntity(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  @NonNull HttpHeaders headers,
                                                                  @NonNull HttpStatusCode statusCode,
                                                                  @NonNull WebRequest request) {

        List<ObjectInvalidResponse> objectInvalidResponses = new ArrayList<>();
        for(FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            objectInvalidResponses.add(new ObjectInvalidResponse(fieldError.getObjectName(),
                    fieldError.getField(),fieldError.getRejectedValue(),
                    messageSource.getMessage(fieldError, LocaleContextHolder.getLocale())));

        }

        Response<T> response = new Response<>();
        response.addErrorsObjectInvalidToResponse("Erro de validação do campo "
                        + objectInvalidResponses.get(0).getField() + ": " + objectInvalidResponses.get(0).getMessage(),
                objectInvalidResponses, statusCode);
        return new ResponseEntity<>(response, statusCode);

    }

    private ResponseEntity<Response<T>> buildResponseEntity(Response<T> response, HttpStatus httpStatus) {
        return new ResponseEntity<>(response, httpStatus);
    }

}
