import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Ventana {
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JSpinner spiId;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JButton btnAgregar;
    private JList<Producto> lstListado;
    private JList<Producto> lstOrdenar;
    private JComboBox<String> cboOrdenar;
    private JButton btnOrdenar;
    private JTextField txtBusquedaID;
    private JButton btnBusquedaID;
    private JTextField txtBusquedaNombre;
    private JButton btnBusquedaNombre;
    private JTextArea textArea1;

    private InventarioProductos inventario = new InventarioProductos();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Inventario de Productos");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    public Ventana() {

        spiId.setModel(new SpinnerNumberModel(1, 1, 1000, 1));

        if (cboOrdenar.getItemCount() == 0) {
            cboOrdenar.addItem("Precio");
            cboOrdenar.addItem("ID");
        }


        llenarListado();
        llenarOrdenado();

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarProducto();
            }
        });

        btnOrdenar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ordenarProductos();
            }
        });

        btnBusquedaID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPorId();
            }
        });

        btnBusquedaNombre.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarPorNombre();
            }
        });
    }

    private void llenarListado() {
        DefaultListModel<Producto> modelo = new DefaultListModel<>();
        for (Producto p : inventario.getProductos()) {
            modelo.addElement(p);
        }
        lstListado.setModel(modelo);
    }
    private void llenarOrdenado() {
        DefaultListModel<Producto> modelo = new DefaultListModel<>();
        for (Producto p : inventario.getProductos()) {
            modelo.addElement(p);
        }
        lstOrdenar.setModel(modelo);
    }

    private void agregarProducto() {
        try {
            int id = (Integer) spiId.getValue();
            String nombre = txtNombre.getText().trim();
            String precioTexto = txtPrecio.getText().trim();
            if (nombre.isEmpty() || precioTexto.isEmpty()) {
                JOptionPane.showMessageDialog(panel1,
                        "Complete todos los campos.",
                        "Advertencia",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            double precio = Double.parseDouble(precioTexto);
            Producto nuevo = new Producto(id, nombre, precio);
            boolean ok = inventario.agregarProducto(nuevo);
            if (ok) {
                JOptionPane.showMessageDialog(panel1,
                        "Producto agregado correctamente.");
                txtNombre.setText("");
                txtPrecio.setText("");
                llenarListado();
                llenarOrdenado();
            } else {
                JOptionPane.showMessageDialog(panel1,
                        "Ya existe un producto con ese ID.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(panel1,
                    "El precio debe ser numérico.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ordenarProductos() {
        String criterio = (String) cboOrdenar.getSelectedItem();
        if ("Precio".equalsIgnoreCase(criterio)) {
            inventario.ordenarPorPrecioDesc();
        } else { // ID
            inventario.ordenarPorId();
        }
        llenarOrdenado();
    }

    private void buscarPorId() {
        String texto = txtBusquedaID.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(panel1,
                    "Ingrese un ID para buscar.");
            return;
        }
        try {
            int id = Integer.parseInt(texto);
            Producto encontrado = inventario.buscarBinariaPorId(id);
            if (encontrado != null) {
                textArea1.setText("Resultado búsqueda por ID:\n" +
                        encontrado.toString());
            } else {
                textArea1.setText("No se encontró producto con ID " + id);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(panel1,
                    "El ID debe ser numérico.");
        }
    }

    private void buscarPorNombre() {
        String nombre = txtBusquedaNombre.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(panel1,
                    "Ingrese un nombre para buscar.");
            return;
        }
        Producto encontrado = inventario.buscarPorNombre(nombre);
        if (encontrado != null) {
            textArea1.setText("Resultado búsqueda por nombre:\n" +
                    encontrado.toString());
        } else {
            textArea1.setText("No se encontró producto con nombre: " + nombre);
        }
    }
}
