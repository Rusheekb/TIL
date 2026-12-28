package lessons.l54_composition;

public class Engine {

    String type;
    
    Engine(String type){
        this.type = type;
    }

    void start(){
        System.out.println("You start the " + this.type + " engine");
    }
}
