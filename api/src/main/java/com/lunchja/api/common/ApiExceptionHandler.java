package com.lunchja.api.common;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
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

	// Anything we did not expect. The details go to our log, never to the visitor
	@ExceptionHandler(Exception.class)
	ProblemDetail handleUnexpected(Exception exception) {
		log.error("Unexpected error", exception);
		return ProblemDetail.forStatusAndDetail(
				HttpStatus.INTERNAL_SERVER_ERROR,
				"Something went wrong. Try again."
		);
	}

	// A value breaks a rule, such as ?size=500
	@Override
	protected ResponseEntity<Object> handleHandlerMethodValidationException(
			HandlerMethodValidationException exception,
			HttpHeaders headers,
			HttpStatusCode status,
			WebRequest request
	) {
		// One parameter can break several rules, so flatMap joins all mistakes into one list
		List<FieldProblem> problems = exception.getParameterValidationResults()
			.stream()
			.flatMap(result -> result.getResolvableErrors()
				.stream()
				.map(error -> new FieldProblem(
					result.getMethodParameter()
						.getParameterName(),
					error.getDefaultMessage())
				)
			)
			.toList();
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
			new FieldProblem(
				exception.getPropertyName(),
				"This value is not valid"
			)
		);
		return badRequest(exception, problems, headers, request);
	}

	private ResponseEntity<Object> badRequest(
		Exception exception,
		List<FieldProblem> problems,
		HttpHeaders headers,
		WebRequest request
	) {
		ProblemDetail body = ProblemDetail.forStatusAndDetail(
			HttpStatus.BAD_REQUEST,
		"Check the marked fields"
		);
		body.setProperty("errors", problems);
		return handleExceptionInternal(exception, body, headers, HttpStatus.BAD_REQUEST, request);
	}

}
