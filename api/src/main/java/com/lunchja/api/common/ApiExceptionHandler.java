package com.lunchja.api.common;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.validation.method.ParameterValidationResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Turns every error into the same JSON shape, called ProblemDetail.
 * The parent class already does this for Spring's own errors, such as an unknown address.
 */
@RestControllerAdvice // listens for errors from all controllers
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);

	@ExceptionHandler(NotFoundException.class)
	ProblemDetail handleNotFound(NotFoundException exception) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
	}

	// Wrong email or password. We never say which one, so nobody can find out which emails exist
	@ExceptionHandler(BadCredentialsException.class)
	ProblemDetail handleWrongLogin(BadCredentialsException exception) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, "Wrong email or password");
	}

	// No token, or a token that is expired or fake
	@ExceptionHandler(AuthenticationException.class)
	ProblemDetail handleNotLoggedIn(AuthenticationException exception) {
		return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, "Please log in again");
	}

	// Anything we did not expect. The details go to our log, never to the visitor
	@ExceptionHandler(Exception.class)
	ProblemDetail handleUnexpected(Exception exception) {
		log.error("Unexpected error", exception);
		return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Something went wrong. Try again.");
	}

	// A field in the JSON body breaks a rule, such as an empty password
	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(
		MethodArgumentNotValidException exception,
		HttpHeaders headers,
		HttpStatusCode status,
		WebRequest request
	) {
		List<FieldProblem> problems = new ArrayList<>();
		for (FieldError error : exception.getFieldErrors()) {
			problems.add(new FieldProblem(error.getField(), error.getDefaultMessage()));
		}
		return badRequest(exception, problems, headers, request);
	}

	// A value in the address breaks a rule, such as ?size=500
	@Override
	protected ResponseEntity<Object> handleHandlerMethodValidationException(
		HandlerMethodValidationException exception,
		HttpHeaders headers,
		HttpStatusCode status,
		WebRequest request
	) {
		List<FieldProblem> problems = new ArrayList<>();
		// Go through each wrong parameter, then through each rule it breaks
		for (ParameterValidationResult result : exception.getParameterValidationResults()) {
			String field = result.getMethodParameter().getParameterName();
			for (MessageSourceResolvable error : result.getResolvableErrors()) {
				problems.add(new FieldProblem(field, error.getDefaultMessage()));
			}
		}
		return badRequest(exception, problems, headers, request);
	}

	// A value has the wrong type, such as ?page=abc
	@Override
	protected ResponseEntity<Object> handleTypeMismatch(
		TypeMismatchException exception,
		HttpHeaders headers,
		HttpStatusCode status,
		WebRequest request
	) {
		List<FieldProblem> problems = List.of(
			new FieldProblem(exception.getPropertyName(),
			"This value is not valid")
		);
		return badRequest(exception, problems, headers, request);
	}

	private ResponseEntity<Object> badRequest(
		Exception exception,
		List<FieldProblem> problems,
		HttpHeaders headers,
		WebRequest request
	) {
		ProblemDetail body = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Check the marked fields");
		body.setProperty("errors", problems);
		return handleExceptionInternal(exception, body, headers, HttpStatus.BAD_REQUEST, request);
	}

}
