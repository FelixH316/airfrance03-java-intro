public class Coche {
    // Attributes
    String modelo;
    int year;
    String color;
    String manufacturer;


    // Constructors
    public Coche(){
    }

    public Coche(String modelo, int year, String color){
        this.modelo = modelo;
        this.year = year;
        this.color = color;
        this.manufacturer = "Honda";
    }


    // Methods
    public void encender(){
        System.out.println("El coche esta encendido");
    }

    public void arrancar(){
        System.out.println("El coche esta arrancando");
    }
}