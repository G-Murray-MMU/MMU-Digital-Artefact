package logic;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ErrorLog {

    public static void logError(String errorMessage) {
        try {
            File logFile = new File("errorLog.txt");
            if (logFile.createNewFile()) {
                System.out.println("Log file created!");
            } else {
                System.out.println("Log file already exists!");
            }

            FileWriter logErrorWriter = new FileWriter(logFile, true);
            String logLine = LocalDateTime.now() + " - " + errorMessage + "\n";
            logErrorWriter.write(logLine);

            logErrorWriter.close();

        } catch (IOException e) {
            System.out.println("An error occurred with the error logger!");

        }
    }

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
