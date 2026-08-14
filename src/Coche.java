public class Coche {
    // Attributes
    private String modelo;
    private int year;
    private String color;
    private String manufacturer;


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

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getManufacturer() {
        return manufacturer;
    }

//    public void setManufacturer(String manufacturer) {
//        this.manufacturer = manufacturer;
//    }
}