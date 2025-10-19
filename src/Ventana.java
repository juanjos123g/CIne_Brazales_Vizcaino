import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel1;
    private JTabbedPane tabbedPane1;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JComboBox cboPelicula;
    private JSpinner spEntradas;
    private JButton btnResetear;
    private JButton btnComprar;
    private JComboBox cboBusqueda;
    private JTextArea txtListado;
    private JButton btnVentas;
    private JLabel lbVentas;

    private Cine cliente = new Cine();
    private double xmen;
    private double mario;
    private double bat;

    int asientosDisponibles = 23;
    int asientosDisponibles1 = 23;
    int asientosDisponibles2 = 23;

    public Ventana() {

        this.xmen = 2.25;
        this.mario = 3.25;
        this.bat = 3.75;

        // Spinner: mínimo 1, máximo 4, paso 1
        spEntradas.setModel(new SpinnerNumberModel(1, 1, 4, 1));

        btnResetear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNombre.setText("");
                txtApellido.setText("");
                cboPelicula.setSelectedIndex(0);
                spEntradas.setValue(1);
            }
        });

        btnComprar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText().trim();
                String apellido = txtApellido.getText().trim();
                String pelicula = cboPelicula.getSelectedItem().toString();
                int entradas = (int) spEntradas.getValue();

                // Validaciones
                if (nombre.isEmpty() || apellido.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Debe ingresar nombre y apellido.");
                    return;
                }

                double precio1 = 0.0;

                if (pelicula.equals("XMEN")) {
                    if (entradas <= asientosDisponibles) {
                        precio1 = xmen * entradas;
                        asientosDisponibles -= entradas;
                        JOptionPane.showMessageDialog(null, "El precio total de XMEN es: $" + precio1 +
                                ". Quedan " + asientosDisponibles + " asientos.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Solo quedan " + asientosDisponibles + " asientos.");
                        return;
                    }
                }

                if (pelicula.equals("MARIO")) {
                    if (entradas <= asientosDisponibles1) {
                        precio1 = mario * entradas;
                        asientosDisponibles1 -= entradas;
                        JOptionPane.showMessageDialog(null, "El precio total de MARIO es: $" + precio1 +
                                ". Quedan " + asientosDisponibles1 + " asientos.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Solo quedan " + asientosDisponibles1 + " asientos.");
                        return;
                    }
                }

                if (pelicula.equals("BATMAN")) {
                    if (entradas <= asientosDisponibles2) {
                        precio1 = bat * entradas;
                        asientosDisponibles2 -= entradas;
                        JOptionPane.showMessageDialog(null, "El precio total de BATMAN es: $" + precio1 +
                                ". Quedan " + asientosDisponibles2 + " asientos.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Solo quedan " + asientosDisponibles2 + " asientos.");
                        return;
                    }
                }

                Cliente a = new Cliente(nombre, apellido, pelicula, entradas, precio1);
                cliente.encolar(a);
            }
        });

        btnVentas.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String busqueda = cboBusqueda.getSelectedItem().toString();
                double totalVentas = 0.0;
                StringBuilder resultado = new StringBuilder();

                for (Cliente c : cliente.getListadoClientes()) {
                    if (c.getPelicula().equalsIgnoreCase(busqueda)) {
                        resultado.append(c.toString());
                        totalVentas += c.getPrecio();
                    }
                }

                if (resultado.length() == 0) {
                    resultado.append("No hay clientes registrados para ").append(busqueda);
                    lbVentas.setText("Total ventas: $0.00");
                } else {
                    lbVentas.setText("Total ventas (" + busqueda + "): $" + String.format("%.2f", totalVentas));
                }

                txtListado.setText(resultado.toString());
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Cine - Ventas");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}

