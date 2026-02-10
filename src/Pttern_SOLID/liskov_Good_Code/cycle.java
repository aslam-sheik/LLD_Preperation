package Pttern_SOLID.liskov_Good_Code;

public class cycle implements NonEngine_vehicle {
    private boolean moving = false;

    void start(){
        applymuscle();
        System.out.println("cycle is moving");
    }

    public void stop(){
        moving = false;
        System.out.println("cycle is stop");
    }

    public void move(){
        if(moving){
            System.out.println("cycle is moving");
        }
    }

    public void applymuscle(){
        moving = true;
        System.out.println("pedalling cycle");
    }

    public void park(){
        System.out.println("cycle is parking");
    }
}
