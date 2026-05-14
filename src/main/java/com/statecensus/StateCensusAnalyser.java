package com.statecensus;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Iterator;

public class StateCensusAnalyser {

    public int loadStateCensusData(String csvFilePath) throws StateCensusAnalyserException {
        if (!csvFilePath.endsWith(".csv")) {
            throw new StateCensusAnalyserException("Incorrect file type", StateCensusAnalyserException.ExceptionType.INCORRECT_TYPE);
        }

        try (BufferedReader reader = Files.newBufferedReader(Paths.get(csvFilePath))) {
            reader.mark(1000);
            String header = reader.readLine();
            if (header != null) {
                if (!header.contains(",")) {
                    throw new StateCensusAnalyserException("Incorrect delimiter", StateCensusAnalyserException.ExceptionType.INCORRECT_DELIMITER);
                }
                if (!header.equals("State,Population,AreaInSqKm,DensityPerSqKm")) {
                    throw new StateCensusAnalyserException("Incorrect header", StateCensusAnalyserException.ExceptionType.INCORRECT_HEADER);
                }
            }
            reader.reset();

            CsvToBeanBuilder<CSVStateCensus> csvToBeanBuilder = new CsvToBeanBuilder<>(reader);
            csvToBeanBuilder.withType(CSVStateCensus.class);
            csvToBeanBuilder.withIgnoreLeadingWhiteSpace(true);
            CsvToBean<CSVStateCensus> csvToBean = csvToBeanBuilder.build();
            Iterator<CSVStateCensus> censusCSVIterator = csvToBean.iterator();

            int numOfEntries = 0;
            while (censusCSVIterator.hasNext()) {
                numOfEntries++;
                censusCSVIterator.next();
            }
            return numOfEntries;
        } catch (IOException e) {
            throw new StateCensusAnalyserException(e.getMessage(), StateCensusAnalyserException.ExceptionType.FILE_NOT_FOUND);
        }
    }

    public int loadStateCodeData(String csvFilePath) throws StateCensusAnalyserException {
        if (!csvFilePath.endsWith(".csv")) {
            throw new StateCensusAnalyserException("Incorrect file type", StateCensusAnalyserException.ExceptionType.INCORRECT_TYPE);
        }

        try (BufferedReader reader = Files.newBufferedReader(Paths.get(csvFilePath))) {
            reader.mark(1000);
            String header = reader.readLine();
            if (header != null) {
                if (!header.contains(",")) {
                    throw new StateCensusAnalyserException("Incorrect delimiter", StateCensusAnalyserException.ExceptionType.INCORRECT_DELIMITER);
                }
                if (!header.equals("SrNo,State Name,TIN,StateCode")) {
                    throw new StateCensusAnalyserException("Incorrect header", StateCensusAnalyserException.ExceptionType.INCORRECT_HEADER);
                }
            }
            reader.reset();

            CsvToBeanBuilder<CSVStates> csvToBeanBuilder = new CsvToBeanBuilder<>(reader);
            csvToBeanBuilder.withType(CSVStates.class);
            csvToBeanBuilder.withIgnoreLeadingWhiteSpace(true);
            CsvToBean<CSVStates> csvToBean = csvToBeanBuilder.build();
            Iterator<CSVStates> stateCodeIterator = csvToBean.iterator();

            int numOfEntries = 0;
            while (stateCodeIterator.hasNext()) {
                numOfEntries++;
                stateCodeIterator.next();
            }
            return numOfEntries;
        } catch (IOException e) {
            throw new StateCensusAnalyserException(e.getMessage(), StateCensusAnalyserException.ExceptionType.FILE_NOT_FOUND);
        }
    }
}
