public class Tienda {
    int stock = 10;


    synchronized void comprarProducto(int numero,int cantidad){
        if (cantidad < stock){
            stock -= cantidad;
            System.out.println("Cliente "+numero+" compró "+cantidad+" productos");
            System.out.println("Stock disponible: "+stock);
        } else{
            System.out.println("Cliente "+numero+" intentó comprar "+cantidad+" productos," +
                    " pero no hay suficiente stock");
        }
    }
}
