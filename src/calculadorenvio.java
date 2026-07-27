public class calculadorenvio {

    public double calcularCosto(pedido pedido, estrategiadeenvios estrategia) {
        return estrategia.calcularCosto(pedido);
    }
}