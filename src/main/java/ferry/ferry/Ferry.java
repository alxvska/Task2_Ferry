package ferry.ferry;

import ferry.ferry.state.*;
import ferry.model.Car;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.*;
import java.util.concurrent.locks.*;

public class Ferry {
    private static final Logger logger = LogManager.getLogger(Ferry.class);

    private final int maxArea;
    private final int maxWeight;

    private int usedArea = 0;
    private int usedWeight = 0;

    private final List<Car> platform = new ArrayList<>();
    private final List<Car> queue = new ArrayList<>();

    private final Lock lock = new ReentrantLock();
    private final Condition canLoad = lock.newCondition();

    private FerryState state = new LoadingState();

    public Ferry(int maxArea, int maxWeight) {
        this.maxArea = maxArea;
        this.maxWeight = maxWeight;
        logger.info("Паром создан: maxArea={}, maxWeight={}", maxArea, maxWeight);
    }

    public void addToQueue(Car car) {
        lock.lock();
        try {
            queue.add(car);
            logger.info("{} встал в очередь", car);
            canLoad.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void process() throws InterruptedException {
        state.handle(this);
    }

    public void setState(FerryState state) {
        this.state = state;
    }

    public void loadCars() {
        lock.lock();
        try {
            while (!queue.isEmpty()) {
                Car car = queue.get(0);
                if (usedArea + car.getArea() <= maxArea &&
                        usedWeight + car.getWeight() <= maxWeight) {

                    queue.remove(0);
                    platform.add(car);
                    usedArea += car.getArea();
                    usedWeight += car.getWeight();
                    logger.info("{} заехал на паром", car);
                } else {
                    break;
                }
            }

            if (!platform.isEmpty()) {
                setState(new MovingState());
            } else {
                canLoad.await();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Загрузка прервана");
        } finally {
            lock.unlock();
        }
    }

    public void unloadCars() {
        lock.lock();
        try {
            for (Car car : platform) {
                logger.info("{} съехал с парома", car);
            }
            platform.clear();
            usedArea = 0;
            usedWeight = 0;
        } finally {
            lock.unlock();
        }
    }
}
