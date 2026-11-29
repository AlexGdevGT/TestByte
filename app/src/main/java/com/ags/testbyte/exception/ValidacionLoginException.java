package com.ags.testbyte.exception;

/**
 * Excepcion usuada en la validación de login
 * @author Alex Godínez
 */
public class ValidacionLoginException extends Exception {

    public ValidacionLoginException() {
        super();
    }

    public ValidacionLoginException(String msg) {
        super(msg);
    }
}
