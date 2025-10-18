package facade;


public class ServiceConstructors implements IService {
    protected String serviceName;
    protected String message;

    public String getServiceName() {
        return serviceName;
    }
    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    @Override
    public void doService() {
        System.out.println(serviceName + ":" + message);
    }
}
