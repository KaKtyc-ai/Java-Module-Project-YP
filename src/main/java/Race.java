import java.lang.reflect.Array;
import java.util.ArrayList;

public class Race {
    int hours = 24;
    ArrayList<Cars> carsList  = new ArrayList<>();
    public void addCar(Cars car) {
        carsList.add(car);
        System.out.println("Машина " +car.nameCars + " добавлена в гонку!");
    }
    public String raceWinner () {
        if (carsList.isEmpty()) {
            return "Гонка пуста, победителя нет.";
        }
        Cars winner = carsList.get(0);
        for (int i = 1; i < carsList.size(); i++) {
            Cars currentCar = carsList.get(i);
            if (currentCar.speedCars > winner.speedCars) {
                winner = currentCar;
            }
        }
        return "Победитель гонки: " + winner.nameCars + " со скоростью " + winner.speedCars;
    }

}
