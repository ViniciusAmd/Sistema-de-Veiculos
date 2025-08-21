public class Moto extends Veiculo{

    public Moto(String marca, String modelo, int ano){
        super(marca, modelo, ano);
    }

    public void mostrarInfo(){
        System.out.println("INFORMACOES DA MOTO!");
        super.mostrarInfo();
    }
}