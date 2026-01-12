package ferry.ferry.state;

import ferry.ferry.Ferry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.TimeUnit;

public class MovingState implements FerryState {
    private static final Logger logger = LogManager.getLogger(MovingState.class);

    @Override
    public void handle(Ferry ferry) throws InterruptedException {
        logger.info("Паром плывет на другой берег...");
        TimeUnit.SECONDS.sleep(2);
        ferry.setState(new UnloadingState());
    }
}
