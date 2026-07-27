public class Enviosdron implements estrategiadeenvios {

    @Override
    public double calcularCosto(pedido pedido) {
        return pedido.getPeso() * 8.0 + 30.0;
    }
}