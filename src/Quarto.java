public class Quarto {
    private int numero;
    private String tipo;
    private double precoDiaria;
    private boolean ocupado;

    public Quarto(int numero, String tipo, double precoDiaria) {
        this.numero = numero;
        this.tipo = tipo;
        this.precoDiaria = precoDiaria;
        this.ocupado = false;
    }   
    
    public int getNumero(){
        return numero;
    }

    public String getTipo(){
        return tipo;
    }

    public double getPrecoDiaria(){
        return precoDiaria;
    }

    public boolean isOcupado(){
        return ocupado;
    }
    public void ocupar() {
        if(ocupado == false){
        ocupado = true;
        }
    }

    public void liberar() {
        if(ocupado == true){
        ocupado = false;
        }
    }

    // DESAFIO EXTRA
    public void alterarTipoEPreco(String novoTipo, double novoPreco) {
        if (novoPreco <= 0){
            System.out.println("Erro: O preço deve ser maior que zero.");
            return;
        } else{
            this.tipo = novoTipo;
            this.precoDiaria = novoPreco;
            System.out.println("Tipo e preço atualizado com sucesso.");
            return;
        }

    }
}