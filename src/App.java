public class App {

    public static void main(String[] args) {

        pedido pedido = new pedido(10);

        calculadorenvio calculador = new calculadorenvio();

        estrategiadeenvios estandar = new enviosestandar();
        estrategiadeenvios express = new enviosexpres();
        estrategiadeenvios internacional = new enviointernacional();
        estrategiadeenvios dron = new Enviosdron();

        System.out.println(
            "Envío estándar: $"
            + calculador.calcularCosto(pedido, estandar)
        );

        System.out.println(
            "Envío express: $"
            + calculador.calcularCosto(pedido, express)
        );

        System.out.println(
            "Envío internacional: $"
            + calculador.calcularCosto(pedido, internacional)
        );

        System.out.println(
            "Envío por dron: $"
            + calculador.calcularCosto(pedido, dron)
        );
    }
}