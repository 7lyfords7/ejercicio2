public class enviointernacional implements estrategiadeenvios {

    @Override
    public double calcularCosto(pedido pedido) {
        return pedido.getPeso() * 5.0 + 20.0;
    }
}