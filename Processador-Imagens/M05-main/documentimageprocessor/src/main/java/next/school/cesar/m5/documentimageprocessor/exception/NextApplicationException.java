package next.school.cesar.m5.documentimageprocessor.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

//@ResponseStatus(value = HttpStatus.BAD_REQUEST)
public class NextApplicationException extends RuntimeException {
	
	public NextApplicationException(String message) {
        super(message);
    }

}
