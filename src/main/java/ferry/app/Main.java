package ferry.app;

import ferry.model.Car;
import ferry.service.CarTask;
import ferry.service.Dispatcher;
import ferry.util.DataLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.concurrent.*;

public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) throws Exception {
        logger.info("Программа запущена");

        List<Car> cars = DataLoader.load("cars.txt");
        logger.info("Загружено машин: {}", cars.size());

        ExecutorService pool = Executors.newFixedThreadPool(4);
        for (Car car : cars) {
            pool.submit(new CarTask(car));
            TimeUnit.MILLISECONDS.sleep(300);
        }

        new Thread(new FerryWorker()).start();
        pool.shutdown();
    }

    static class FerryWorker implements Runnable {
        @Override
        public void run() {
            try {
                while (true) {
                    Dispatcher.getInstance().getFerry().process();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
