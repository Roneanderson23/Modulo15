package factory;

public abstract class Car {

    private int HorsePower;
    private String fuelSource;
    private String color;

    public Car(int horsePower, String fuelSource, String color) {
        HorsePower = horsePower;
        this.fuelSource = fuelSource;
        this.color = color;
    }

    public void startEngine(){
        System.out.println("O " + fuelSource + "ENGINE " + HorsePower + " esta pouco" );
    }
    public void clean(){
        System.out.println("Cor do carro" + color.toLowerCase() + "color shines");
    }

    public void mechanicCheck(){
        System.out.println("carro checado pelo mecanico. grato! " + fuelSource + "ENGINE " + HorsePower + " esta pouco" );
    }
    public void fuelCar(){
        System.out.println("Carro abastecido" + fuelSource.toLowerCase());
    }


}
