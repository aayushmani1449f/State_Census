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
}
