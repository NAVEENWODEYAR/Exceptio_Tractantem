package com.gowri.arrExcptn;

import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * @author NaveenWodeyar
 * @date 02-Dec-2026 9:14:54 am
 */

class DataReader {
	
    // Declares a checked exception
    public void readFile() throws IOException {
        System.out.println("DataReader: reading generic data source...");
        throw new IOException("Base I/O failure");
    }

    // Declares no exception
    public void parse() {
        System.out.println("DataReader: parsing data...");
    }
}


class FileDataReader extends DataReader {

    // 1. Valid: throws a NARROWER checked exception (FileNotFoundException extends IOException)
    @Override
    public void readFile() throws FileNotFoundException {
        System.out.println("FileDataReader: reading file...");
        throw new FileNotFoundException("Target file missing");
    }

    // 2. Valid: unchecked exceptions have no overriding restriction
    @Override
    public void parse() throws IllegalArgumentException {
        System.out.println("FileDataReader: parsing file...");
        throw new IllegalArgumentException("Malformed record");
    }
}


class MemoryDataReader extends DataReader {

    // 3. Valid: overriding method may declare NO checked exceptions
    @Override
    public void readFile() {
        System.out.println("MemoryDataReader: reading from in-memory buffer...");
    }
}

/*
 * INVALID EXAMPLES (Would fail to compile):
 *
 * class BroadExceptionReader extends DataReader {
 *     @Override
 *     public void readFile() throws Exception { // Compile error: Exception is broader than IOException
 *     }
 * }
 *
 * class CheckedAddedReader extends DataReader {
 *     @Override
 *     public void parse() throws IOException { // Compile error: parent parse() declares no checked exception
 *     }
 * }
 */

public class ExceptionOverridingDemo {

    public static void main(String[] args) {
    	
        DataReader fileReader = new FileDataReader();
        try {
            // Compile-time type is DataReader (expects IOException),
            // runtime object is FileDataReader (throws FileNotFoundException).
            fileReader.readFile();
        } catch (IOException ex) {
            System.out.println("Caught expected IOException: " + ex.getMessage());
        }

        DataReader memoryReader = new MemoryDataReader();
        try {
            // No exception thrown at runtime
            memoryReader.readFile();
        } catch (IOException ex) {
            System.out.println("Unexpected I/O error: " + ex.getMessage());
        }

        DataReader parser = new FileDataReader();
        try {
            parser.parse();
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught unchecked exception: " + ex.getMessage());
            System.out.println("Exception occurred in main: " + ex);
        }
    }
    
}