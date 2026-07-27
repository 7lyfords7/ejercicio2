public class enviosexpres implements estrategiadeenvios {

    @Override
    public double calcularCosto(pedido pedido) {
        return pedido.getPeso() * 2.5 + 5.0;
    }
}