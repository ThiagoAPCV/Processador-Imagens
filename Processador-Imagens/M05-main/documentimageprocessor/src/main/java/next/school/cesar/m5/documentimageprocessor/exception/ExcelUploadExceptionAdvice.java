package next.school.cesar.m5.documentimageprocessor.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExcelUploadExceptionAdvice {
	
	 @ExceptionHandler(NextApplicationException.class)
	  public ResponseEntity<NextApplicationException> handleMaxSizeException(NextApplicationException exc) {
	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exc);
	  }

}
