public class Carro extends Veiculo{

    int portas;
    
    public Carro(String marca, String modelo, int portas, int ano){
        super(marca, modelo, ano);
        this.portas = portas;
        
    }

    public void mostrarInfo(){
        System.out.println("INFORMACOES DO CARRO!");
        super.mostrarInfo();
        System.out.println("Numeros de portas: " + portas);
    }

}