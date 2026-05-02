package StepTracker;

import java.util.Scanner;

public class StepTracker {
    Scanner scanner;
    MonthData[] monthToData = new MonthData[12];
    int goalByStepsPerDay = 10_000;

    public StepTracker(Scanner scanner) {
        this.scanner = scanner;

        for (int i = 0; i < monthToData.length; i++) {
            monthToData[i] = new MonthData();
        }
    }

    void addNewNumberStepsPerDay(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите номер месяца");
        // ввод и проверка номера месяца
        int mouth = scanner.nextInt();
        if (mouth < 1 || mouth > 12){
            System.out.println("Вы ввели не корректный номер месяца");
            return;
        }

        System.out.println("Введите день от 1 до 30 (включительно)");
        // ввод и проверка дня
        int days = scanner.nextInt();
        if (days < 1 || days > 30){
            System.out.println("Вы ввели не корректный номер дня");
            return;
        }

        System.out.println("Введите количество шагов");
        // ввод и проверка количества шагов
        int step = scanner.nextInt();
        if (step < 0){
            System.out.println("");
            return;
        }


        // Получение соответствующего объекта MonthData из массива
//        MonthData monthData =  ;
//        // Сохранение полученных данных
//        monthData.days[] = ;
    }

//    void changeStepGoal(){

    //}
}
