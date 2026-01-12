package ferry.service;

import ferry.ferry.Ferry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Dispatcher {
    private static Dispatcher instance;
    private static final Logger logger = LogManager.getLogger(Dispatcher.class);

    private final Ferry ferry;

    private Dispatcher() {
        ferry = new Ferry(10, 5000);
        logger.info("Диспетчер создан");
    }

    public static Dispatcher getInstance() {
        if (instance == null) {
            instance = new Dispatcher();
        }
        return instance;
    }

    public Ferry getFerry() {
        return ferry;
    }
}
