package factory;

public class SemContratoFactory extends Factory{
    @Override
    Car retrieveCar(String requestedGrade) {
        if ("B".equals(requestedGrade)) {
            return new OpalaCar(250, "cheio", "preta");
        }else {
            return new Bugatti(500, "cheio", "branco");
        }
    }
}
