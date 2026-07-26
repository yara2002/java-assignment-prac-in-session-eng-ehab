package yaraSix;

public interface Vehicle {
    void start();

    default void stop(){
        System.out.println("Vehicles stops");
    }
}
