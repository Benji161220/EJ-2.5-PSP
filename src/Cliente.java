public class Cliente extends Thread{
    int numero;
    Tienda tienda;
    int cantidad;

    public Cliente(int numero,Tienda tienda, int cantidad) {
        this.numero = numero;
        this.tienda = tienda;
        this.cantidad = cantidad;
    }

    @Override
    public void run() {
        tienda.comprarProducto(numero,cantidad);
    }
}
