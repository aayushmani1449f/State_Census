package com.statecensus;

import org.junit.Assert;
import org.junit.Test;

public class StateCensusAnalyserTest {

    private static final String STATE_CENSUS_CSV_FILE_PATH = "src/test/resources/IndiaStateCensusData.csv";

    @Test
    public void givenIndianCensusCSVFile_WhenCorrect_ShouldReturnExactCount() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            int numOfRecords = analyser.loadStateCensusData(STATE_CENSUS_CSV_FILE_PATH);
            Assert.assertEquals(3, numOfRecords);
        } catch (StateCensusAnalyserException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void givenIndianCensusCSVFile_WhenWrongFile_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCensusData("src/test/resources/WrongFile.csv");
        } catch (StateCensusAnalyserException e) {
            Assert.assertEquals(StateCensusAnalyserException.ExceptionType.FILE_NOT_FOUND, e.type);
        }
    }

    @Test
    public void givenIndianCensusCSVFile_WhenWrongType_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCensusData("src/test/resources/IndiaStateCensusData.txt");
        } catch (StateCensusAnalyserException e) {
            Assert.assertEquals(StateCensusAnalyserException.ExceptionType.INCORRECT_TYPE, e.type);
        }
    }

    @Test
    public void givenIndianCensusCSVFile_WhenWrongDelimiter_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCensusData("src/test/resources/IndiaStateCensusDataWrongDelimiter.csv");
        } catch (StateCensusAnalyserException e) {
            Assert.assertEquals(StateCensusAnalyserException.ExceptionType.INCORRECT_DELIMITER, e.type);
        }
    }

    @Test
    public void givenIndianCensusCSVFile_WhenWrongHeader_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCensusData("src/test/resources/IndiaStateCensusDataWrongHeader.csv");
        } catch (StateCensusAnalyserException e) {
            Assert.assertEquals(StateCensusAnalyserException.ExceptionType.INCORRECT_HEADER, e.type);
        }
    }

    private static final String STATE_CODE_CSV_FILE_PATH = "src/test/resources/IndiaStateCode.csv";

    @Test
    public void givenIndianStateCodeCSVFile_WhenCorrect_ShouldReturnExactCount() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            int numOfRecords = analyser.loadStateCodeData(STATE_CODE_CSV_FILE_PATH);
            Assert.assertEquals(3, numOfRecords);
        } catch (StateCensusAnalyserException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void givenIndianStateCodeCSVFile_WhenWrongFile_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCodeData("src/test/resources/WrongStateCodeFile.csv");
        } catch (StateCensusAnalyserException e) {
            Assert.assertEquals(StateCensusAnalyserException.ExceptionType.FILE_NOT_FOUND, e.type);
        }
    }

    @Test
    public void givenIndianStateCodeCSVFile_WhenWrongType_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCodeData("src/test/resources/IndiaStateCode.txt");
        } catch (StateCensusAnalyserException e) {
            Assert.assertEquals(StateCensusAnalyserException.ExceptionType.INCORRECT_TYPE, e.type);
        }
    }

    @Test
    public void givenIndianStateCodeCSVFile_WhenWrongDelimiter_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCodeData("src/test/resources/IndiaStateCodeWrongDelimiter.csv");
        } catch (StateCensusAnalyserException e) {
            Assert.assertEquals(StateCensusAnalyserException.ExceptionType.INCORRECT_DELIMITER, e.type);
        }
    }

    @Test
    public void givenIndianStateCodeCSVFile_WhenWrongHeader_ShouldThrowException() {
        try {
            StateCensusAnalyser analyser = new StateCensusAnalyser();
            analyser.loadStateCodeData("src/test/resources/IndiaStateCodeWrongHeader.csv");
        } catch (StateCensusAnalyserException e) {
            Assert.assertEquals(StateCensusAnalyserException.ExceptionType.INCORRECT_HEADER, e.type);
        }
    }
}
