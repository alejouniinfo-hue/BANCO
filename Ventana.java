import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Ventana extends JFrame {

    private JTextField txtCliente, txtCodigo, txtPeso, txtDistancia;
    private JComboBox<String> comboTipo;
    private JTextArea area;
    private ArrayList<Envio> lista = new ArrayList<>();

    public Ventana() {

        setTitle("Sistema de Envíos");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔹 PANEL DE DATOS
        JPanel panelDatos = new JPanel(new GridLayout(5, 2, 5, 5));

        panelDatos.add(new JLabel("Cliente:"));
        txtCliente = new JTextField();
        panelDatos.add(txtCliente);

        panelDatos.add(new JLabel("Código:"));
        txtCodigo = new JTextField();
        panelDatos.add(txtCodigo);

        panelDatos.add(new JLabel("Peso:"));
        txtPeso = new JTextField();
        panelDatos.add(txtPeso);

        panelDatos.add(new JLabel("Distancia:"));
        txtDistancia = new JTextField();
        panelDatos.add(txtDistancia);

        panelDatos.add(new JLabel("Tipo:"));
        comboTipo = new JComboBox<>(new String[]{"Terrestre", "Aéreo", "Marítimo"});
        panelDatos.add(comboTipo);

        add(panelDatos, BorderLayout.NORTH);

        // 🔹 ÁREA DE TEXTO
        area = new JTextArea();
        add(new JScrollPane(area), BorderLayout.CENTER);

        // 🔹 BOTONES
        JButton btnAgregar = new JButton("Agregar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnListar = new JButton("Listar");

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnListar);

        add(panelBotones, BorderLayout.SOUTH);

        // 🔹 EVENTO AGREGAR
        btnAgregar.addActionListener(e -> {
            try {
                String cliente = txtCliente.getText();
                String codigo = txtCodigo.getText();
                double peso = Double.parseDouble(txtPeso.getText());
                double distancia = Double.parseDouble(txtDistancia.getText());

                Envio envio = null;

                switch (comboTipo.getSelectedIndex()) {
                    case 0:
                        envio = new EnvioTerrestre(cliente, codigo, peso, distancia);
                        break;
                    case 1:
                        envio = new EnvioAereo(cliente, codigo, peso, distancia);
                        break;
                    case 2:
                        envio = new EnvioMaritimo(cliente, codigo, peso, distancia);
                        break;
                }

                lista.add(envio);
                JOptionPane.showMessageDialog(this, "Envío agregado");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en los datos");
            }
        });

        // 🔹 EVENTO ELIMINAR
        btnEliminar.addActionListener(e -> {
            String codigo = txtCodigo.getText();

            if (codigo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un código");
                return;
            }

            boolean eliminado = lista.removeIf(env -> env.getCodigo().equals(codigo));

            if (eliminado)
                JOptionPane.showMessageDialog(this, "Envío eliminado");
            else
                JOptionPane.showMessageDialog(this, "Código no encontrado");
        });

        // 🔹 EVENTO LISTAR
        btnListar.addActionListener(e -> {
            area.setText("");

            for (Envio env : lista) {
                area.append(env.toString() + "\n");
            }
        });
    }
}
