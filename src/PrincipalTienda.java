public class PrincipalTienda {
    public static void main(String[] args) {
        Cliente[] clientes = new Cliente[3];
        Tienda tienda = new Tienda();
        clientes[0] = new Cliente(1,tienda, 5);
        clientes[1] = new Cliente(2,tienda, 8);
        clientes[2] = new Cliente(3,tienda, 3);
        for (int i = 0; i < 3; i++) {
            clientes[i].start();
        }
    }
}