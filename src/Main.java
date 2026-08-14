import javax.xml.transform.Source;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

void main() {
    Coche coche1 = new Coche();
    coche1.setColor("Rojo");
    coche1.setYear(2010);
    coche1.setModelo("Mustang");

    System.out.println("El coche 1 tiene color: " + coche1.getColor());
    System.out.println("El fabricante del coche 1 es: " + coche1.getManufacturer());
    coche1.arrancar();

    Coche coche2 = new Coche("Tsuru", 2001, "Silver");
    System.out.println("\nEl coche 2 tiene el modelo: " + coche2.getModelo());
    System.out.println("El fabricante del coche 2 es: " + coche2.getManufacturer());

    Coche coche3 = new Coche("H3", 2008, "Yellow");
//    coche3.manufacturer = "Hummer";
//    coche3.setManufacturer("Hummer");
    System.out.println("\nEl coche 3 tiene el modelo: " + coche3.getModelo());
    System.out.println("El fabricante del coche 3 es: " + coche3.getManufacturer());
}
