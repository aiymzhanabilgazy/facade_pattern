package facade;

public class Facade {
    private Reception reception;
    private Doctor doctor;
    private Pharmacy pharmacy;

    private String startMessage;

    public Facade(){
        this.reception = new Reception();
        this.doctor = new Doctor();
        this.pharmacy = new Pharmacy();
        this.startMessage = "Starting hospital treatment process...";


    }

    public String getStartMessage() {
        return startMessage;
    }
    public void setStartMessage(String startMessage) {
        this.startMessage = startMessage;
    }



    public Reception getReception() {
        return reception;
    }
    public void setReception(Reception reception) {
        this.reception = reception;
    }

    public Pharmacy getPharmacy() {
        return pharmacy;
    }
    public void setPharmacy(Pharmacy pharmacy) {
        this.pharmacy = pharmacy;
    }

    public Doctor getDoctor() {
        return doctor;
    }
    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }



    public void StartOfTreatment () {
        System.out.println(startMessage);
        reception.doService();
        doctor.doService();
        pharmacy.doService();
    }


}