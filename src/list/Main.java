package list;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean exit = false;
        Scanner scanner = new Scanner(System.in);
        TaskManager logics = new TaskManager();

        while (!exit){
            printMenu();
            String number = scanner.nextLine();
            if (number.equals("1")){
                System.out.println("Введите задачу для планирования:");
                String words = scanner.nextLine();
                logics.add(words);
            } else if (number.equals("2")) {
                System.out.println("Список задач:");
                logics.forList();
            }else if (number.equals("3")){
                System.out.println("Введите номер задачи для удаления");
                int task = scanner.nextInt();
                logics.delete(task);
            }else if (number.equals("0")){
                exit = true;
                System.out.println("Пока");
            }else {
                System.out.println("Введите корректное значения ");
            }
            System.out.println();
        }
    }


    public static void printMenu(){
        System.out.println("Выберите действие: \n" +
                "1. Добавить задачу \n" +
                "2. Вывести список задач \n" +
                "3. Удалить задачу \n" +
                "0. Выход");
    }
}
