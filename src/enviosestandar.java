public class enviosestandar implements estrategiadeenvios {

    @Override
    public double calcularCosto(pedido pedido) {
        return pedido.getPeso() * 1.5;
    }
}