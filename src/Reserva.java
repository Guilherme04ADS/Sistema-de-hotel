public class Reserva {
    private int idReserva;
    private Hospede hospede;
    private Quarto quarto;
    private int dias;
    private double valorTotal;

    public Reserva(int idReserva, Hospede hospede, Quarto quarto, int dias) {
        this.idReserva = idReserva;
        this.hospede = hospede;
        this.quarto = quarto;
        this.dias = dias;
        this.valorTotal = quarto.getPrecoDiaria() * dias;
         
    }
    public int getIdReserva(){
        return idReserva;
    }
    
    public Hospede getHospede(){
        return hospede;
    }

    public Quarto getQuarto(){
        return quarto;
    }
    
    public int getDias(){
        return dias;
    }

    public double getValorTotal(){
        return valorTotal;
    }
    
}