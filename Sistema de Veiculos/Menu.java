public class Menu{
    public static void main(String[] args){

        Carro c = new Carro("Hyundai", "Creta", 4, 2025);
        Moto m = new Moto("Honda", "Fan 160", 2023);

        c.mostrarInfo();
        System.out.println();
        m.mostrarInfo();

    }
}