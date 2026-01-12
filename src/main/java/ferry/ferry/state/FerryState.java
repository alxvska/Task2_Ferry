package ferry.ferry.state;

import ferry.ferry.Ferry;

public interface FerryState {
    void handle(Ferry ferry) throws InterruptedException;
}
