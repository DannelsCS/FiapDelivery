public class Rota {
    private Pacote pacote;
    private Veiculo veiculo;

    public Rota(Pacote pacote, Veiculo veiculo){
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public void iniciarEntrega(){
        System.out.println(
                "Levando o pacote " + pacote.getCodigo() +
                " no veiculo " + veiculo.getPlaca()
        );
    }
}