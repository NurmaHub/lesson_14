public class Bot {
    protected String name;
    String specialization;

    public Bot(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
        System.out.println("Чат-бот " + name + " создан");
        System.out.println("Категория бота: " + specialization);
    }
}

class Conversation {
    String botName;
    String botSpecialization;
    String greeting;

    public Conversation(Bot bot, String greeting) { // конструктор принимает объект
        this.botName = bot.name; // значения нужно сохранить в полях объекта-параметра
        this.botSpecialization = bot.specialization;
        this.greeting = greeting;
        System.out.println(greeting + ", " + botName + "!");
        System.out.println(botSpecialization + " - отличная тема для разговора!");
    }
}