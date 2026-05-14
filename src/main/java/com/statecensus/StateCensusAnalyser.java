package com.statecensus;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Iterator;

public class StateCensusAnalyser {

    public int loadStateCensusData(String csvFilePath) throws StateCensusAnalyserException {
        return loadCSVData(csvFilePath, CSVStateCensus.class, "State,Population,AreaInSqKm,DensityPerSqKm");
    }

    public int loadStateCodeData(String csvFilePath) throws StateCensusAnalyserException {
        return loadCSVData(csvFilePath, CSVStates.class, "SrNo,State Name,TIN,StateCode");
    }

    private <E> int loadCSVData(String csvFilePath, Class<E> csvClass, String expectedHeader) throws StateCensusAnalyserException {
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
                if (!header.equals(expectedHeader)) {
                    throw new StateCensusAnalyserException("Incorrect header", StateCensusAnalyserException.ExceptionType.INCORRECT_HEADER);
                }
            }
            reader.reset();

            ICSVBuilder csvBuilder = CSVBuilderFactory.createCSVBuilder();
            Iterator<E> csvIterator = csvBuilder.getCSVFileIterator(reader, csvClass);

            int numOfEntries = 0;
            while (csvIterator.hasNext()) {
                numOfEntries++;
                csvIterator.next();
            }
            return numOfEntries;
        } catch (IOException e) {
            throw new StateCensusAnalyserException(e.getMessage(), StateCensusAnalyserException.ExceptionType.FILE_NOT_FOUND);
        } catch (RuntimeException e) {
            if (e.getMessage() != null && e.getMessage().contains("Error capturing CSV header")) {
                throw new StateCensusAnalyserException(e.getMessage(), StateCensusAnalyserException.ExceptionType.INCORRECT_HEADER);
            }
            throw new StateCensusAnalyserException(e.getMessage(), StateCensusAnalyserException.ExceptionType.INCORRECT_DELIMITER);
        }
    }
}
