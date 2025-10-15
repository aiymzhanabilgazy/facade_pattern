package facade;

public class Reception implements IService {
    @Override
    public void doService() {
        System.out.println("The patient registers at the reception and is directed to the doctor.");
    }
}
