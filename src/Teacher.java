public class Teacher {
    int numberOfPupils;
    int numberOfLesson;
    String name;

    public Teacher(int numberOfPupils, int numberOfLesson, String name) {
        this.numberOfPupils = numberOfPupils;
        this.numberOfLesson = numberOfLesson;
        this.name = name;
    }
}

class GymTeacher extends Teacher{
    int basketballLesson;
    int swimmingLesson;
    int freeLesson;

    public GymTeacher(int numberOfPupils, int numberOfLesson, String name, int basketballLesson, int swimmingLesson) {
        super(numberOfPupils, numberOfLesson, name);
        this.basketballLesson = basketballLesson;
        this.swimmingLesson = swimmingLesson;
        freeLesson = numberOfLesson - basketballLesson - swimmingLesson;
    }

    public void printInfo(){
        System.out.println(name);
        System.out.println(numberOfPupils);
        System.out.println(numberOfLesson);
        System.out.println(swimmingLesson);
        System.out.println(basketballLesson);
        System.out.println(freeLesson);

    }
}