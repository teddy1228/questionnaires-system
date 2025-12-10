package com.qsn.exception;

import com.qsn.util.R;
import com.qsn.util.QsnEnum;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;

@RestControllerAdvice
public class QsnExceptionHandler {

    /**
     * Handle custom exceptions
     */
    @ExceptionHandler(QsnException.class)
    public R handleUserExistException(QsnException e) {
        return R.error(e.getCode(), e.getMsg());
    }

    @ExceptionHandler(IOException.class)
    public R handleIOException(IOException e) {
        return R.error(500, QsnEnum.FILE_OPTION_ERROR.getMsg());
    }

    @ExceptionHandler(QsnFileException.class)
    public R handleUserExistException(QsnFileException e) {
        return R.error(500, QsnEnum.FILE_UPLOAD_FORMAT_ERROR.getMsg());
    }
}
