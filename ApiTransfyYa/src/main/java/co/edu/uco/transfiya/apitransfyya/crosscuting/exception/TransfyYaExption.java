package co.edu.uco.transfiya.apitransfyya.crosscuting.exception;

public class TransfyYaExption extends RuntimeException {
    public static final long serialVersionUID = -433023700129543247L;
    public Throwable rootException;
    public String userMessage;
    public  String technicalMessage;



    public TransfyYaExption create(final String userMessage, final String technicalMessage) {
        return new TransfyYaExption(new Exception(), userMessage, technicalMessage);
    }


}
