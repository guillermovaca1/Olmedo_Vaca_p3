import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class InventarioProductos {

    private ArrayList<Producto> productos;

    public InventarioProductos () {
        productos = new ArrayList<>();
        cargarDatosIniciales();
    }

    public ArrayList<Producto> getProductos(){
        return productos;
    }

    public boolean agregarProducto(Producto producto) {
        for (Producto producto1 : productos) {
            if (producto1.getId() == producto.getId()) {
                return false;
            }
        }
        productos.add(producto);
        return true;
    }

    public Producto buscarPorNombre(String nombre){
        nombre = nombre.trim().toLowerCase();
        for(Producto p : productos){
            if (p.getNombre().toLowerCase().contains(nombre)){
                return p;
            }
        }
        return null;
    }

    public void cargarDatosIniciales() {
        Producto p1 = new Producto(1, "Camaron 100g", 4.99);
        Producto p2 = new Producto(2, "Cangrejo 100g", 7.99);
        Producto p3 = new Producto(3, "Calamar 100g", 3.99);
        Producto p4 = new Producto(4, "Langosta", 14.99);
        Producto p5 = new Producto(5, "Pescado dorado 100g", 3.99);

        agregarProducto(p1);
        agregarProducto(p2);
        agregarProducto(p3);
        agregarProducto(p4);
        agregarProducto(p5);

    }

    public void ordenarPorPrecioDesc(){
        for(int i = 0; i < productos.size() - 1; i++){
            for (int j = 0; j <productos.size()- 1 - i; j++){
                if (productos.get(j).getPrecio()<productos.get(j+1).getPrecio()){
                    Producto aux= productos.get(j);
                    productos.set(j, productos.get(j+1));
                    productos.set(j + 1,aux);
                }
            }
        }
    }

    public void ordenarPorId(){
        for (int i = 0; i<productos.size()-1;i++){
            for (int j = 0; j<productos.size()-1-i;j++){
                if (productos.get(j).getId() < productos.get(j+1).getId()){
                    Producto aux = productos.get(j);
                    productos.set(j, productos.get(j+1));
                    productos.set(j+1,aux);
                }
            }
        }
    }

    public Producto buscarBinariaPorId(int idBuscado){
        ordenarPorId();

        int inicio= 0;
        int fin = productos.size()-1;

        while(inicio <= fin){
            int medio = (inicio + fin)/2;
            int idMedio= productos.get(medio).getId();
            if (idMedio <= idBuscado){
                return productos.get(medio);
            } else if (idBuscado<idMedio) {
                fin = medio-1;
            }else {
                inicio = medio +1;
            }
        }
        return null;
    }

}
