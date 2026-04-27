package bus;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class Ventana {

    private JPanel panel1;
    private JButton comprarButton;
    private JTextField textField1; // Cédula
    private JTextField textField2; // Nombre del pasajero
    private JComboBox comboBox1;   // Ruta
    private JTextField textField3; // Número de boletos
    private JTextArea textArea1;   // Detalle de compra

    private JLabel BolVenQG;
    private JLabel BolDispQG;
    private JLabel BolVenQC;
    private JLabel BolDispQC;
    private JLabel BolVenQL;
    private JLabel BolDispQL;
    private JLabel TotalRecaudado;

    private Bus bus = new Bus();

    private Map<String, Integer> boletosPorCedula = new HashMap<>();

    public Ventana() {

        cargarRutas();
        actualizarLabels();

        textArea1.setEditable(false);

        comprarButton.addActionListener(e -> realizarCompra());
    }

    private void cargarRutas() {
        comboBox1.removeAllItems();
        comboBox1.addItem("QUITO - GUAYAQUIL");
        comboBox1.addItem("QUITO - CUENCA");
        comboBox1.addItem("QUITO - LOJA");
    }

    private void realizarCompra() {

        String ruta = comboBox1.getSelectedItem().toString();
        String cedula = textField1.getText().trim();
        String nombre = textField2.getText().trim();
        String boletosTexto = textField3.getText().trim();

        if (cedula.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe ingresar la cédula del pasajero.");
            textField1.requestFocus();
            return;
        }

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe ingresar el nombre del pasajero.");
            textField2.requestFocus();
            return;
        }

        if (boletosTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe ingresar el número de boletos.");
            textField3.requestFocus();
            return;
        }

        int cantidad;

        try {
            cantidad = Integer.parseInt(boletosTexto);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "El número de boletos debe ser un valor numérico entero.");
            textField3.requestFocus();
            return;
        }

        if (!bus.validarBoletos(cantidad)) {
            JOptionPane.showMessageDialog(null, "Solo se permite comprar entre 1 y 5 boletos por transacción.");
            textField3.requestFocus();
            return;
        }

        int boletosActualesCedula = boletosPorCedula.getOrDefault(cedula, 0);

        if (boletosActualesCedula + cantidad > 5) {
            JOptionPane.showMessageDialog(
                    null,
                    "Esta cédula ya tiene " + boletosActualesCedula +
                            " boleto(s) comprados. No puede superar el máximo de 5 boletos por cédula."
            );
            return;
        }

        if (!bus.hayEspacio(ruta, cantidad)) {
            JOptionPane.showMessageDialog(
                    null,
                    "No hay suficientes asientos disponibles para la ruta seleccionada."
            );
            return;
        }

        double total = bus.comprar(ruta, cantidad);

        boletosPorCedula.put(cedula, boletosActualesCedula + cantidad);

        textArea1.append(
                "Ruta: " + ruta + "\n" +
                        "Cantidad de boletos: " + cantidad + "\n" +
                        "Pasajero: " + nombre + "\n" +
                        "Precio total: $" + String.format("%.2f", total) + "\n" +
                        "------------------------------------------\n"
        );

        actualizarLabels();
        limpiarCampos();

        JOptionPane.showMessageDialog(null, "Compra realizada correctamente.");
    }

    private void actualizarLabels() {

        int vendidosQG = bus.getVendidos("QUITO - GUAYAQUIL");
        int vendidosQC = bus.getVendidos("QUITO - CUENCA");
        int vendidosQL = bus.getVendidos("QUITO - LOJA");

        BolVenQG.setText(String.valueOf(vendidosQG));
        BolVenQC.setText(String.valueOf(vendidosQC));
        BolVenQL.setText(String.valueOf(vendidosQL));

        BolDispQG.setText(String.valueOf(20 - vendidosQG));
        BolDispQC.setText(String.valueOf(20 - vendidosQC));
        BolDispQL.setText(String.valueOf(20 - vendidosQL));

        TotalRecaudado.setText("$" + String.format("%.2f", bus.getTotalRecaudado()));
    }

    private void limpiarCampos() {
        textField1.setText("");
        textField2.setText("");
        textField3.setText("");
        comboBox1.setSelectedIndex(0);
        textField1.requestFocus();
    }

    public static void main(String[] args) {

        JFrame frame = new JFrame("Venta de boletos de autobús");
        frame.setContentPane(new Ventana().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}