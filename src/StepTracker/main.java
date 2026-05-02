    package StepTracker;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StepTracker stepTracker = new StepTracker(scanner);
        String input;
        boolean exit = false;
        while (!exit){
            printMenu();
             input = scanner.nextLine();
             switch (input){
                 case "1":
                     System.out.println("Выполняется команда 1\n");
                     stepTracker.addNewNumberStepsPerDay();
                     break;
                 case "2":
                     System.out.println("Выполняется команда 2\n");
                     break;
                 case "3":
                     System.out.println("Выполняется команда 3\n");
                     break;
                 case "0":
                     System.out.println("Выход из программы.\n");
                     exit = true;
                     break;
                 default:
                     System.out.println("Неверный ввод. Попробуйте снова.\n");
                     break;
             }
        }

    }

    public static void printMenu(){
        System.out.println("Выберите действие:\n"+
                "1. Ввести количество шагов за определённый день\n"+
                "2. Изменить цель по количеству шагов в день\n" +
                "3. Напечатать статистику за определённый месяц\n" +
                "0. Выйти из приложения");
    }
}
