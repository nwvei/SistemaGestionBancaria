/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import controlador.ControladorHistorial;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import modelo.Movimiento;
import utilidades.FormatoColones;
import utilidades.FormatoFecha;

/**
 *
 * @author Adriel
 */
public class PanelHistorial extends javax.swing.JPanel {

    private ControladorHistorial controlador;

    public PanelHistorial() {
        initComponents();
        tblMovimientos.setDefaultRenderer(Object.class, new RenderizadorEstado());
        tblMovimientos.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblMovimientos.getColumnModel().getColumn(0).setPreferredWidth(32);
        tblMovimientos.getColumnModel().getColumn(1).setPreferredWidth(122);
        tblMovimientos.getColumnModel().getColumn(2).setPreferredWidth(92);
        tblMovimientos.getColumnModel().getColumn(3).setPreferredWidth(262);
        tblMovimientos.getColumnModel().getColumn(4).setPreferredWidth(262);
        tblMovimientos.getColumnModel().getColumn(5).setPreferredWidth(104);
        tblMovimientos.getColumnModel().getColumn(6).setPreferredWidth(72);
        tblMovimientos.getColumnModel().getColumn(7).setPreferredWidth(224);
    }

    public void setControlador(ControladorHistorial controlador) {
        this.controlador = controlador;
    }

    public String getFiltro() {
        return txtFiltro.getText().trim();
    }

    public void limpiarFiltro() {
        txtFiltro.setText("");
    }

    public void mostrarMovimientos(ArrayList<Movimiento> movimientos) {
        DefaultTableModel modelo = (DefaultTableModel) tblMovimientos.getModel();
        modelo.setRowCount(0);
        for (Movimiento movimiento : movimientos) {
            modelo.addRow(new Object[]{movimiento.getIdMovimiento(), FormatoFecha.formatear(movimiento.getFecha()),
                movimiento.getTipo().getDescripcion(), textoCuenta(movimiento.getCuentaOrigen()),
                textoCuenta(movimiento.getCuentaDestino()), FormatoColones.formatear(movimiento.getMonto()),
                movimiento.getEstado().getDescripcion(), movimiento.getDetalle()});
        }
        lblTotal.setText("Movimientos: " + movimientos.size());
    }

    private String textoCuenta(String numero) {
        if (numero == null) {
            return "—";
        }
        return numero;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblFiltro = new javax.swing.JLabel();
        txtFiltro = new javax.swing.JTextField();
        btnFiltrar = new javax.swing.JButton();
        btnTodos = new javax.swing.JButton();
        scrMovimientos = new javax.swing.JScrollPane();
        tblMovimientos = new javax.swing.JTable();
        lblTotal = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        lblFiltro.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblFiltro.setForeground(new java.awt.Color(30, 41, 59));
        lblFiltro.setText("Filtrar por número de cuenta");

        txtFiltro.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtFiltro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFiltroActionPerformed(evt);
            }
        });

        btnFiltrar.setBackground(new java.awt.Color(37, 99, 235));
        btnFiltrar.setBorderPainted(false);
        btnFiltrar.setFocusPainted(false);
        btnFiltrar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFiltrar.setForeground(new java.awt.Color(255, 255, 255));
        btnFiltrar.setOpaque(true);
        btnFiltrar.setText("Filtrar");
        btnFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarActionPerformed(evt);
            }
        });

        btnTodos.setBackground(new java.awt.Color(100, 116, 139));
        btnTodos.setBorderPainted(false);
        btnTodos.setFocusPainted(false);
        btnTodos.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTodos.setForeground(new java.awt.Color(255, 255, 255));
        btnTodos.setOpaque(true);
        btnTodos.setText("Ver todos");
        btnTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTodosActionPerformed(evt);
            }
        });

        tblMovimientos.setFillsViewportHeight(true);
        tblMovimientos.getTableHeader().setReorderingAllowed(false);
        tblMovimientos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Fecha", "Tipo", "Cuenta de origen", "Cuenta de destino", "Monto", "Estado", "Detalle"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblMovimientos.setRowHeight(26);
        tblMovimientos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrMovimientos.setViewportView(tblMovimientos);

        lblTotal.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(100, 116, 139));
        lblTotal.setText("Movimientos: 0");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFiltro)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtFiltro, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
                        .addGap(10, 10, 10)
                        .addComponent(btnFiltrar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnTodos, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(scrMovimientos, javax.swing.GroupLayout.DEFAULT_SIZE, 1170, Short.MAX_VALUE)
                    .addComponent(lblTotal))
                .addGap(12, 12, 12))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblFiltro)
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(txtFiltro, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTodos, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(scrMovimientos, javax.swing.GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(lblTotal)
                .addGap(12, 12, 12))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtFiltroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFiltroActionPerformed
        controlador.actualizar();
    }//GEN-LAST:event_txtFiltroActionPerformed

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        controlador.actualizar();
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void btnTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodosActionPerformed
        controlador.verTodos();
    }//GEN-LAST:event_btnTodosActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnTodos;
    private javax.swing.JLabel lblFiltro;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JScrollPane scrMovimientos;
    private javax.swing.JTable tblMovimientos;
    private javax.swing.JTextField txtFiltro;
    // End of variables declaration//GEN-END:variables
}
