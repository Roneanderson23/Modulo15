package factory;

public class ContratoFactory extends Factory{


    @Override
    Car retrieveCar(String requestGrade) {
        if ("A".equals(requestGrade)) {
            return new CorolaCar(100, " Cheio ", " Azul ");
        }else {
            return new FordCar(500, " Tanque cheio: "," cinza ");
        }
    }
}
