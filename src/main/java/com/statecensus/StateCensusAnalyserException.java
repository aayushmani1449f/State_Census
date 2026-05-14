package com.statecensus;

public class StateCensusAnalyserException extends Exception {
    
    public enum ExceptionType {
        FILE_NOT_FOUND, INCORRECT_TYPE, INCORRECT_DELIMITER, INCORRECT_HEADER, UNABLE_TO_PARSE
    }
    
    public ExceptionType type;
    
    public StateCensusAnalyserException(String message, ExceptionType type) {
        super(message);
        this.type = type;
    }
}
