import jason.asSyntax.Structure;
import jason.environment.Environment;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class BEnv extends Environment {

    private Logger logger = Logger.getLogger("big.mas2j." + BEnv.class.getName());
    private long startTime;
    private FileHandler fileHandler;

    @Override
    public void init(String[] args) {
        super.init(args);
        startTime = System.currentTimeMillis();

        try {
            String logFilePath = "D:\\MasterThesis\\Project\\FinalProjects\\AgentSyncTimer\\mas_logs.txt";
            fileHandler = new FileHandler(logFilePath, true);
            logger.addHandler(fileHandler);
            SimpleFormatter formatter = new SimpleFormatter();
            fileHandler.setFormatter(formatter);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean executeAction(String ag, Structure action) {
        logger.info("Executing: " + action);
        return true;
    }

    @Override
    public void stop() {
        long executionTime = System.currentTimeMillis() - startTime;
        super.stop();

        if (fileHandler != null) {
            fileHandler.close();
        }

        System.out.println("Total execution time: " + executionTime + " ms");
        printMemoryUsage();
    }

    private void printMemoryUsage() {
        long totalMemory = Runtime.getRuntime().totalMemory();
        long freeMemory = Runtime.getRuntime().freeMemory();
        long usedMemory = totalMemory - freeMemory;

        System.out.println("Memory Usage:");
        System.out.println("  Total Memory: " + totalMemory / (1024 * 1024) + " MB");
        System.out.println("  Free Memory: " + freeMemory / (1024 * 1024) + " MB");
        System.out.println("  Used Memory: " + usedMemory / (1024 * 1024) + " MB");
    }

    public static void main(String[] args) {
        BEnv env = new BEnv();
        env.init(args);

        env.executeAction("ping", new Structure("action1"));
        env.executeAction("pong", new Structure("action2"));

        env.stop();
    }
}
