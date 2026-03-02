package factory;

public class Customer {

    //gradeRequest = solicitação de nota
    //hasCompanyContract = contrato
    private String grandeRequest;
    private boolean hasCompanyContract;

    //metodos do customer = cliente
    public Customer(String grandeRequest, boolean hasCompanyContract) {
        this.grandeRequest = grandeRequest;
        this.hasCompanyContract = hasCompanyContract;
    }


    //criando metodos para ter acesso ao getter e setter
    public  boolean hasCompanyContract() {
        return hasCompanyContract;
    }

    public String getGrandeRequest() {
        return grandeRequest;
    }
}
