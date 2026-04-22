public class Principal {
    public static void main(String[] args) {

        Veiculo caminhao = new Caminhao("ABC1234", 1000, 6);
        Veiculo moto = new Moto("XYZ9999", 50, true);

        Pacote pacote = new Pacote("BR999", 10.5, null);

        Rota rota1 = new Rota(pacote, caminhao);
        rota1.iniciarEntrega();

        Rota rota2 = new Rota(pacote, moto);
        rota2.iniciarEntrega();
    }
}
