import java.util.Scanner;

public class prac {
    public static void main(String[] args) {
        Hamster bite = new Hamster("Байт",2,350, "Рыжий");
        Hamster ninja = new Hamster("Ниндзя",1,250, "Белый");
        Hamster kuzya = new Hamster("Кузя",3,450, "Пятнистый");
        Hamster paskal = new Hamster( "Паскаль",2,320, "Чёрный");



        System.out.println(bite.name);
        System.out.println(ninja.name);
        System.out.println(kuzya.name);
        System.out.println(paskal.name);
    }












    public static void sayHello(){
        System.out.println("Hello");
    }

    public static void oneParam(int param){

    }

    public static int returnValue(){
        return 10;
    }

    public static String giveMeYour(String name, String andSecondName){
        return "Your full name is" + name + " " + andSecondName;
    }

    public static int calcMoney(int[] array){
        return 10;
    }
}

