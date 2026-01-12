package ferry.ferry.state;

import ferry.ferry.Ferry;

public class LoadingState implements FerryState {
    @Override
    public void handle(Ferry ferry) {
        ferry.loadCars();
    }
}
