package factory;

public class Programa {

    public static void main(String args[]){
        Customer cliente = new Customer("A", false);
        Factory factory = getFactory(cliente);
        Car car = factory.create(cliente.getGrandeRequest());
        car.startEngine();
    }

    private static Factory getFactory(Customer cliente) {
        if (cliente.hasCompanyContract()){
            return new ContratoFactory();
        }else {
            return new SemContratoFactory();
        }
    }
}
