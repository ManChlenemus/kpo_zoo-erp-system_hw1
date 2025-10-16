package zoo.ui;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import zoo.models.animals.Animal;
import zoo.models.animals.impl.*;
import zoo.models.items.Thing;
import zoo.models.items.impl.Computer;
import zoo.models.items.impl.Table;
import zoo.service.impl.ZooService;

import java.util.Scanner;

@Component
public class ConsoleRunner implements CommandLineRunner {

    private final ZooService zooService;
    private final Scanner scanner;

    @Autowired
    public ConsoleRunner(ZooService zooService) {
        this.zooService = zooService;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Добро пожаловать в интерактивную ERP-систему Московского зоопарка!");

        while (true) {
            displayMenu();
            System.out.print("Выберите опцию: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1": handleAdmitAnimal(); break;
                    case "2": handlePlaceThingOnBalance(); break;
                    case "3": handleCalculateFood(); break;
                    case "4": handleShowContactZooAnimals(); break;
                    case "5": handleShowInventoryList(); break;
                    case "0":
                        System.out.println("Спасибо за использование системы. До свидания!");
                        return;
                    default:
                        System.out.println("Неверная опция. Пожалуйста, попробуйте снова.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Произошла ошибка: " + e.getMessage() + ". Пожалуйста, попробуйте снова.");
            }
            System.out.println("\n--- Нажмите Enter для продолжения ---");
            scanner.nextLine();
        }
    }

    private void displayMenu() {
        System.out.println("\n========== МЕНЮ ==========");
        System.out.println("1. Принять новое животное");
        System.out.println("2. Поставить вещь на баланс");
        System.out.println("3. Показать отчет по потреблению пищи");
        System.out.println("4. Показать кандидатов в контактный зоопарк");
        System.out.println("5. Показать полный инвентаризационный отчет");
        System.out.println("--------------------------");
        System.out.println("0. Выход");
        System.out.println("==========================");
    }

    private void handleAdmitAnimal() {
        System.out.println("--- Прием нового животного ---");
        System.out.println("Выберите тип животного:");
        System.out.println("1. Тигр");
        System.out.println("2. Волк");
        System.out.println("3. Обезьяна");
        System.out.println("4. Кролик");
        String typeChoice = scanner.nextLine();

        System.out.print("Введите имя: ");
        String name = scanner.nextLine();
        int foodAmount = readIntInput("Введите кол-во еды в день (кг): ");

        Animal animal = null;
        switch (typeChoice) {
            case "1": {
                animal = new Tiger(name, foodAmount);
                break;
            }
            case "2": {
                animal = new Wolf(name, foodAmount);
                break;
            }
            case "3": {
                int kindness = readIntInput("Введите уровень доброты (1-10): ");
                animal = new Monkey(name, foodAmount, kindness);
                break;
            }
            case "4": {
                int kindness = readIntInput("Введите уровень доброты (1-10): ");
                animal = new Rabbit(name, foodAmount, kindness);
                break;
            }
            default: {
                System.out.println("Неизвестный тип животного.");
                return;
            }
        }
        zooService.admitAnimal(animal);
    }

    private void handlePlaceThingOnBalance() {
        System.out.println("--- Постановка вещи на баланс ---");
        System.out.println("Выберите тип вещи:");
        System.out.println("1. Стол");
        System.out.println("2. Компьютер");
        String typeChoice = scanner.nextLine();

        System.out.print("Введите конкретное название (например, 'Bebra phone' или 'poco 9000 superUltraMegaPro'): ");
        String name = scanner.nextLine();

        Thing thing = null;
        switch (typeChoice) {
            case "1":
                thing = new Table(name);
                break;
            case "2":
                thing = new Computer(name);
                break;
            default:
                System.out.println("Неизвестный тип вещи.");
                return;
        }
        zooService.placeThingOnBalance(thing);
    }

    private void handleCalculateFood() {
        System.out.println("--- Отчет по потреблению пищи ---");
        int totalFood = zooService.calculateTotalFoodRequired();
        System.out.printf("Общее количество еды для всех животных: %d кг/день\n", totalFood);
    }

    private void handleShowContactZooAnimals() {
        System.out.println("--- Кандидаты в контактный зоопарк ---");
        var contactAnimals = zooService.getContactAnimals();
        if (contactAnimals.isEmpty()) {
            System.out.println("Животных, подходящих для контактного зоопарка, нет.");
        } else {
            contactAnimals.forEach(animal -> System.out.println(" - " + animal));
        }
    }

    private void handleShowInventoryList() {
        System.out.println("--- Инвентаризационный отчет ---");
        var inventory = zooService.getInventoryList();
        if (inventory.isEmpty()) {
            System.out.println("На балансе ничего нет.");
        } else {
            inventory.forEach(item -> System.out.println(" - " + item));
        }
    }

    private int readIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }
}