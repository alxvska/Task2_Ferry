package ferry.ferry.state;

import ferry.ferry.Ferry;

public class UnloadingState implements FerryState {
    @Override
    public void handle(Ferry ferry) {
        ferry.unloadCars();
        ferry.setState(new LoadingState());
    }
}
