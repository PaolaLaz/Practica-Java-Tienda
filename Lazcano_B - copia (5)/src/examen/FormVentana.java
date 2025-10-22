package examen;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class FormVentana extends JFrame {

    int index = 0;
    Entidad[] productos;

    public FormVentana() {

        productos = new Entidad[10];

        /*Archivo admin = new Archivo();
        index = admin.ArregloAAcrhivo(productos, index, "Reporte");*/
     
        this.setSize(600, 400);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setTitle("CREMERIA");
        this.setLayout(null);

        
        JLabel lblID;
        lblID = new JLabel();
        lblID.setText("ID Producto:");
        lblID.setBounds(10, 10, 100, 25);

        JLabel lblNombre;
        lblNombre = new JLabel();
        lblNombre.setText("Nombre:");
        lblNombre.setBounds(10, 50, 100, 25);
        
        JLabel lblExistencias;
        lblExistencias = new JLabel();
        lblExistencias.setText("Existencias:");
        lblExistencias.setBounds(10, 100, 100, 25);
        
        JLabel lblUnidad;
        lblUnidad = new JLabel();
        lblUnidad.setText("Unidad (Kg, g, L)");
        lblUnidad.setBounds(10, 150, 100, 25);

        JLabel lblPrecio;
        lblPrecio = new JLabel();
        lblPrecio.setText("Precio (Pesos)");
        lblPrecio.setBounds(10, 200, 100, 25);
        
        JLabel lblDescripcion;
        lblDescripcion = new JLabel();
        lblDescripcion.setText("Descripción");
        lblDescripcion.setBounds(10, 250, 100, 25);

        JTextField txtID;
        txtID = new JTextField();
        txtID.setText("");
        txtID.setBounds(150, 10, 100, 25);
        
        JTextField txtNombre;
        txtNombre = new JTextField();
        txtNombre.setText("");
        txtNombre.setBounds(150, 50, 100, 25);

        JTextField txtExistencias;
        txtExistencias = new JTextField();
        txtExistencias.setText("");
        txtExistencias.setBounds(150, 100, 100, 25);
        
        JTextField txtUnidad;
        txtUnidad = new JTextField();
        txtUnidad.setText("");
        txtUnidad.setBounds(150, 150, 100, 25);
        
        JTextField txtPrecio;
        txtPrecio = new JTextField();
        txtPrecio.setText("");
        txtPrecio.setBounds(150, 200, 100, 25);
        
        JTextField txtDescripcion;
        txtDescripcion = new JTextField();
        txtDescripcion.setText("");
        txtDescripcion.setBounds(150, 250, 100, 25);

        JButton btnAgregar;
        btnAgregar = new JButton();
        btnAgregar.setText("Agregar");
        btnAgregar.setBounds(280, 50, 100, 25);
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Entidad Agregar = new Entidad();
                Agregar.setId(txtID.getText());
                Agregar.setNombre(txtNombre.getText());
                Agregar.setExistencias(Integer.parseInt(txtExistencias.getText()));
                Agregar.setUnidad(txtUnidad.getText());                           
                Agregar.setPrecio(Integer.parseInt(txtPrecio.getText()));
                Agregar.setDescripcion(txtDescripcion.getText());
                
                
                if(txtID.getText().isEmpty() || txtNombre.getText().isEmpty() || txtExistencias.getText().isEmpty() || txtUnidad.getText().isEmpty() || txtPrecio.getText().isEmpty() || txtDescripcion.getText().isEmpty()){
                JOptionPane.showMessageDialog(rootPane, "No debe dejar campos vacios");
                   }
                   else{     
                JOptionPane.showMessageDialog(rootPane, "Agregado exitosamente");
                Trabajo tra1 = new Trabajo();
                index = tra1.AgregarProducto(index, productos, Agregar);
            }
            }
        });

        JButton btnBuscar;
        btnBuscar = new JButton();
        btnBuscar.setText("Buscar");
        btnBuscar.setBounds(280, 10, 100, 25);
        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ncb = txtID.getText();
                Trabajo tra1 = new Trabajo();
                int pos = tra1.BuscarProductoXID(productos, ncb, index);

                if (pos == -1) {
                    JOptionPane.showMessageDialog(rootPane, "No se encontro la producto");
                } else {
                    JOptionPane.showMessageDialog(rootPane, "Producto encontrado exitosamente");
                    txtNombre.setText(productos[pos].getNombre());
                    txtExistencias.setText(String.valueOf(productos[pos].getExistencias()));
                    txtUnidad.setText(productos[pos].getUnidad());
                    txtPrecio.setText(String.valueOf(productos[pos].getPrecio()));
                    txtDescripcion.setText(productos[pos].getDescripcion());

                }
            }
        });

        JButton btnEliminar;
        btnEliminar = new JButton();
        btnEliminar.setText("Eliminar");
        btnEliminar.setBounds(400, 10, 100, 25);
        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Entidad Eliminar = new Entidad();
                Eliminar.setId(txtID.getText());

                Trabajo t1 = new Trabajo();
                int res = t1.Eliminar(productos, index, Eliminar);

                if (res == -1) {
                    JOptionPane.showMessageDialog(rootPane, "No se encontro el producto");
                } else {
                    JOptionPane.showMessageDialog(rootPane, "Producto eliminado");
                    index = res;
                }
            }
        });

        JButton btnActualizar;
        btnActualizar = new JButton();
        btnActualizar.setText("Actualizar");
        btnActualizar.setBounds(400, 50, 100, 25);
        btnActualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Entidad Actualizar = new Entidad();
                Actualizar.setId(txtID.getText());
                Actualizar.setNombre(txtNombre.getText());
                Actualizar.setExistencias(Integer.parseInt(txtExistencias.getText()));
                Actualizar.setUnidad(txtUnidad.getText());                           
                Actualizar.setPrecio(Integer.parseInt(txtPrecio.getText()));
                Actualizar.setDescripcion(txtDescripcion.getText());

                Trabajo t1 = new Trabajo();
                int res = t1.Actualizar(productos, index, Actualizar);

                if (txtID.getText().isEmpty() || txtNombre.getText().isEmpty() || txtExistencias.getText().isEmpty() || txtUnidad.getText().isEmpty() || txtPrecio.getText().isEmpty() || txtDescripcion.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(rootPane, "No debe dejar campos vacios");
                    }else if(res == -100) {
                        JOptionPane.showMessageDialog(rootPane, "No se encontró el producto");
                    }else {
                        JOptionPane.showMessageDialog(rootPane, "Actualización exitosa");
                    }
            }
        });
        
        JButton btnVender;
        btnVender = new JButton();
        btnVender.setText("Vender");
        btnVender.setBounds(350, 100, 100, 25); 
        btnVender.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Entidad Vender = new Entidad();
           
                Vender.setId(txtID.getText());
                Vender.setExistencias(Integer.parseInt(txtExistencias.getText()));

                Trabajo t1 = new Trabajo();
                int pos = t1.VenderProducto(productos, index, Vender);

                if (pos ==-1) {
                    JOptionPane.showMessageDialog(rootPane, "Producto agotado");
                }else {
                    JOptionPane.showMessageDialog(rootPane, "Venta exitosa");
                }
            }
        });  
        JButton btnReporte;
        btnReporte = new JButton();
        btnReporte.setText("Reporte Ex0");
        btnReporte.setBounds(335, 160, 130, 25);
        btnReporte.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) { 
                Archivo arch = new Archivo();
                arch.ArregloAAcrhivo(productos, index, "Reporte");         
                JOptionPane.showMessageDialog(rootPane, "Reporte generado\nRevisarCarpeta");      
            }
        });

        //Paso 4: Agregar control a el JFrame
        this.add(lblID);
        this.add(lblNombre);
        this.add(lblExistencias);
        this.add(lblUnidad);
        this.add(lblPrecio);
        this.add(lblDescripcion);
        
        this.add(txtID);
        this.add(txtNombre);
        this.add(txtExistencias);
        this.add(txtUnidad);
        this.add(txtPrecio);
        this.add(txtDescripcion);
        
        this.add(btnAgregar);
        this.add(btnActualizar);
        this.add(btnBuscar);
        this.add(btnVender);
        this.add(btnEliminar);
        this.add(btnReporte);
        this.setVisible(true);

    }
}
