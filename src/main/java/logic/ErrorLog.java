/* 
* ErrorLog.java is a class that provides logging functionality.
* Errors are written to errorlog.txt toether with date and timestamp
* to help with analysis of defects.
 */
package logic;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ErrorLog {

    //creation of logFile and logLine message
    public static void logError(String errorMessage) {
        try {
            File logFile = new File("errorLog.txt");
            FileWriter logErrorWriter = new FileWriter(logFile, true); //set as true to append to the log file.
            String logLine = LocalDateTime.now() + " - " + errorMessage + "\n";
            logErrorWriter.write(logLine);

            logErrorWriter.close();

        } catch (IOException e) {
            System.out.println("An error occurred with the error logger!");

        }
    }

    // Delete logFile
    public static void deleteLog() {

        File logFile = new File("errorLog.txt");
        if (logFile.exists()) {
            logFile.delete();
            System.out.println("Log file deleted!");
        } else {
            System.out.println("Error deleting Log File!");
        }

    }

}
