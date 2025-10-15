package facade;

public class Doctor implements IService {
    @Override
    public void doService() {
        System.out.println("The doctor threats the patient and prescribes medications.");
    }
}
