package facade;

public class Pharmacy implements IService {
    @Override
    public void doService() {
        System.out.println("Pharmacy provides prescribed medicines to the patient.");
    }
}
