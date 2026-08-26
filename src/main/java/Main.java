import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Добро пожаловать на гонку 24 часа Ле-Мана!");
        Race race = new Race();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите данные машин. Всего будет 3 машины.");

        for (int i = 0; i < 3; i++) {
            System.out.println("- Регистрация машины №" + (i + 1) + " ---");

            System.out.print("Введите название машины: ");
            String nameCars = scanner.nextLine();

            System.out.print("Введите скорость машины (число): ");

            double speedCars = 0;
            boolean isValid = false;

            while (!isValid) {
                if (scanner.hasNextDouble()) {
                    speedCars = scanner.nextDouble();
                    if (speedCars >= 1 && speedCars <= 300) {
                        isValid = true;
                    } else {
                        System.out.print("Ошибка: скорость должна быть от 1 до 300 км/ч. Попробуйте снова: ");
                        }
                } else {
                    System.out.print("Ошибка: введите только число! Попробуйте снова: ");
                    scanner.nextLine();
                }
            }
            scanner.nextLine();
            Cars newCar = new Cars(nameCars, speedCars);
            race.addCar(newCar);
        }

        System.out.println("Гонка началась!\n " + race.raceWinner());

        scanner.close();
    }
}