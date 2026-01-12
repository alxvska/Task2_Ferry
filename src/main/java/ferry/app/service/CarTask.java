package ferry.service;

import ferry.model.Car;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.concurrent.Callable;

public class CarTask implements Callable<Void> {
    private static final Logger logger = LogManager.getLogger(CarTask.class);
    private final Car car;

    public CarTask(Car car) {
        this.car = car;
    }

    @Override
    public Void call() {
        logger.info("{} начал движение к парому", car);
        Dispatcher.getInstance().getFerry().addToQueue(car);
        return null;
    }
}
