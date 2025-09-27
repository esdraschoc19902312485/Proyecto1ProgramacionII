package vista;

import dao.AutoDAO;
import modelo.Auto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TiendaAutosGUI extends JFrame {
    private final AutoDAO autoDAO;
    private JTable tablaAutos;
    private DefaultTableModel modeloTabla;
    
    public TiendaAutosGUI() {
        autoDAO = new AutoDAO();
        initComponents();
        cargarAutos();
    }
    
    private void initComponents() {
        setTitle("Tienda de Autos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout());
        
        JButton btnAgregar = new JButton("Agregar Auto");
        JButton btnEditar = new JButton("Editar Auto");
        JButton btnEliminar = new JButton("Eliminar Auto");
        JButton btnBuscar = new JButton("Buscar por Marca");
        JButton btnActualizar = new JButton("Actualizar Lista");
        
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnActualizar);
        
        // Tabla de autos
        String[] columnas = {"ID", "Marca", "Modelo", "Año", "Precio", "Color"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaAutos = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaAutos);
        
        panelPrincipal.add(panelBotones, BorderLayout.NORTH);
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);
        
        add(panelPrincipal);
        
        // Listeners de botones
        btnAgregar.addActionListener(e -> agregarAuto());
        btnEditar.addActionListener(e -> editarAuto());
        btnEliminar.addActionListener(e -> eliminarAuto());
        btnBuscar.addActionListener(e -> buscarAuto());
        btnActualizar.addActionListener(e -> cargarAutos());
    }
    
    private void cargarAutos() {
        modeloTabla.setRowCount(0);
        List<Auto> autos = autoDAO.obtenerTodosAutos();
        
        for (Auto auto : autos) {
            Object[] fila = {
                auto.getId(),
                auto.getMarca(),
                auto.getModelo(),
                auto.getAño(),
                auto.getPrecio(),
                auto.getColor()
            };
            modeloTabla.addRow(fila);
        }
    }
    
    private void agregarAuto() {
        JTextField txtMarca = new JTextField();
        JTextField txtModelo = new JTextField();
        JTextField txtAño = new JTextField();
        JTextField txtPrecio = new JTextField();
        JTextField txtColor = new JTextField();
        
        Object[] campos = {
            "Marca:", txtMarca,
            "Modelo:", txtModelo,
            "Año:", txtAño,
            "Precio:", txtPrecio,
            "Color:", txtColor
        };
        
        int opcion = JOptionPane.showConfirmDialog(this, campos, "Agregar Auto", 
                JOptionPane.OK_CANCEL_OPTION);
        
        if (opcion == JOptionPane.OK_OPTION) {
            try {
                Auto auto = new Auto();
                auto.setMarca(txtMarca.getText());
                auto.setModelo(txtModelo.getText());
                auto.setAño(Integer.parseInt(txtAño.getText()));
                auto.setPrecio(Double.parseDouble(txtPrecio.getText()));
                auto.setColor(txtColor.getText());
                
                if (autoDAO.crearAuto(auto)) {
                    JOptionPane.showMessageDialog(this, "Auto agregado exitosamente");
                    cargarAutos();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Error en los datos ingresados");
            }
        }
    }
    
    private void editarAuto() {
        int filaSeleccionada = tablaAutos.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un auto para editar");
            return;
        }
        
        int id = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
        // Aquí implementar la edición similar a agregarAuto()
    }
    
    private void eliminarAuto() {
        int filaSeleccionada = tablaAutos.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un auto para eliminar");
            return;
        }
        
        int id = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
        int confirmacion = JOptionPane.showConfirmDialog(this, 
                "¿Está seguro de eliminar este auto?", "Confirmar", 
                JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            if (autoDAO.eliminarAuto(id)) {
                JOptionPane.showMessageDialog(this, "Auto eliminado exitosamente");
                cargarAutos();
            }
        }
    }
    
    private void buscarAuto() {
        String marca = JOptionPane.showInputDialog(this, "Ingrese la marca a buscar:");
        if (marca != null && !marca.trim().isEmpty()) {
            modeloTabla.setRowCount(0);
            List<Auto> autos = autoDAO.buscarPorMarca(marca);
            
            for (Auto auto : autos) {
                Object[] fila = {
                    auto.getId(),
                    auto.getMarca(),
                    auto.getModelo(),
                    auto.getAño(),
                    auto.getPrecio(),
                    auto.getColor()
                };
                modeloTabla.addRow(fila);
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TiendaAutosGUI().setVisible(true);
        });
    }
}