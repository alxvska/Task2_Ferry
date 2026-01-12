package ferry.util;

import ferry.model.*;

import java.io.*;
import java.util.*;

public class DataLoader {
    public static List<Car> load(String path) throws Exception {
        List<Car> cars = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                cars.add(new Car(
                        Integer.parseInt(p[0]),
                        CarType.valueOf(p[1]),
                        Integer.parseInt(p[2]),
                        Integer.parseInt(p[3])
                ));
            }
        }
        return cars;
    }
}
