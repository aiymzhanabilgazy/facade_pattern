package facade;

public class Pharmacy extends ServiceConstructors{

    public Pharmacy() {
        this.serviceName = "Pharmacy";
        this.message = "Pharmacy provides prescribed medicines to the patient.";
    }
    @Override
    public void doService() {
        super.doService();
    }
}
