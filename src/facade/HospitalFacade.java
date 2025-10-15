package facade;

public class HospitalFacade {
    Reception reception = new Reception();
    Doctor doctor = new Doctor();
    Pharmacy pharmacy = new Pharmacy();

    public void StartOfTreatment () {
        reception.doService();
        doctor.doService();
        pharmacy.doService();
    }

}