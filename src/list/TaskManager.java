package list;

public class TaskManager {
    TaskList module = new TaskList();

    void add (String example){
        module.tasks.add(example);
    }

    void forList(){
        for (int i = 0; i<module.tasks.size(); i++){
            System.out.println((i + 1) + ". " + module.tasks.get(i));
        }
    }

    void delete(int index){
        module.tasks.remove(index-1);
    }
}
