/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import controlador.ControladorCuenta;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;
import modelo.Cuenta;
import utilidades.FormatoColones;
import utilidades.FormatoFecha;

/**
 *
 * @author Adriel
 */
public class PanelCuentas extends javax.swing.JPanel {

    private ControladorCuenta controlador;

    public PanelCuentas() {
        initComponents();
        tblCuentas.setDefaultRenderer(Object.class, new RenderizadorEstado());
        tblCuentas.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblCuentas.getColumnModel().getColumn(0).setPreferredWidth(50);
        tblCuentas.getColumnModel().getColumn(1).setPreferredWidth(330);
        tblCuentas.getColumnModel().getColumn(2).setPreferredWidth(250);
        tblCuentas.getColumnModel().getColumn(3).setPreferredWidth(170);
        tblCuentas.getColumnModel().getColumn(4).setPreferredWidth(180);
        tblCuentas.getColumnModel().getColumn(5).setPreferredWidth(100);
    }

    public void setControlador(ControladorCuenta controlador) {
        this.controlador = controlador;
    }

    public Cliente getClienteSeleccionado() {
        return (Cliente) cmbCliente.getSelectedItem();
    }

    public Cliente getClienteFiltro() {
        return (Cliente) cmbFiltro.getSelectedItem();
    }

    public int getFilaSeleccionada() {
        return tblCuentas.getSelectedRow();
    }

    public void mostrarClientes(ArrayList<Cliente> clientes) {
        Cliente elegido = getClienteSeleccionado();
        Cliente filtrado = getClienteFiltro();
        cmbCliente.removeAllItems();
        cmbFiltro.removeAllItems();
        cmbFiltro.addItem(new Cliente(0, "", "Todos los clientes", "", ""));
        for (Cliente cliente : clientes) {
            cmbCliente.addItem(cliente);
            cmbFiltro.addItem(cliente);
            if (elegido != null && elegido.getIdCliente() == cliente.getIdCliente()) {
                cmbCliente.setSelectedItem(cliente);
            }
            if (filtrado != null && filtrado.getIdCliente() == cliente.getIdCliente()) {
                cmbFiltro.setSelectedItem(cliente);
            }
        }
    }

    public void mostrarCuentas(ArrayList<Cuenta> cuentas) {
        DefaultTableModel modelo = (DefaultTableModel) tblCuentas.getModel();
        modelo.setRowCount(0);
        for (Cuenta cuenta : cuentas) {
            modelo.addRow(new Object[]{cuenta.getIdCuenta(), cuenta.getNumeroCuenta(), cuenta.getPropietario(),
                FormatoColones.formatear(cuenta.getSaldo()), FormatoFecha.formatear(cuenta.getFechaApertura()),
                cuenta.getEstado().getDescripcion()});
        }
    }

    public void habilitarAcciones(boolean habilitar) {
        btnCrear.setEnabled(habilitar);
        btnCerrar.setEnabled(habilitar);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCliente = new javax.swing.JLabel();
        cmbCliente = new javax.swing.JComboBox<>();
        btnCrear = new javax.swing.JButton();
        lblFiltro = new javax.swing.JLabel();
        cmbFiltro = new javax.swing.JComboBox<>();
        btnCerrar = new javax.swing.JButton();
        scrCuentas = new javax.swing.JScrollPane();
        tblCuentas = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));

        lblCliente.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblCliente.setForeground(new java.awt.Color(30, 41, 59));
        lblCliente.setText("Seleccionar cliente");

        cmbCliente.setBackground(new java.awt.Color(255, 255, 255));
        cmbCliente.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N

        btnCrear.setBackground(new java.awt.Color(22, 101, 52));
        btnCrear.setBorderPainted(false);
        btnCrear.setFocusPainted(false);
        btnCrear.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCrear.setForeground(new java.awt.Color(255, 255, 255));
        btnCrear.setOpaque(true);
        btnCrear.setText("Crear cuenta");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });

        lblFiltro.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblFiltro.setForeground(new java.awt.Color(30, 41, 59));
        lblFiltro.setText("Filtrar por cliente");

        cmbFiltro.setBackground(new java.awt.Color(255, 255, 255));
        cmbFiltro.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbFiltro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbFiltroActionPerformed(evt);
            }
        });

        btnCerrar.setBackground(new java.awt.Color(185, 28, 28));
        btnCerrar.setBorderPainted(false);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCerrar.setForeground(new java.awt.Color(255, 255, 255));
        btnCerrar.setOpaque(true);
        btnCerrar.setText("Cerrar cuenta");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        tblCuentas.setFillsViewportHeight(true);
        tblCuentas.getTableHeader().setReorderingAllowed(false);
        tblCuentas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Número de cuenta", "Propietario", "Saldo", "Fecha de apertura", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblCuentas.setRowHeight(26);
        tblCuentas.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrCuentas.setViewportView(tblCuentas);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCliente)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblFiltro)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cmbFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 480, Short.MAX_VALUE)
                        .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(scrCuentas, javax.swing.GroupLayout.DEFAULT_SIZE, 1100, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblCliente)
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(cmbCliente, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCrear, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(lblFiltro)
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(cmbFiltro, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCerrar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(scrCuentas, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        controlador.crear();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void cmbFiltroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFiltroActionPerformed
        if (controlador != null) {
            controlador.filtrar();
        }
    }//GEN-LAST:event_cmbFiltroActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        controlador.cerrar();
    }//GEN-LAST:event_btnCerrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnCrear;
    private javax.swing.JComboBox<modelo.Cliente> cmbCliente;
    private javax.swing.JComboBox<modelo.Cliente> cmbFiltro;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblFiltro;
    private javax.swing.JScrollPane scrCuentas;
    private javax.swing.JTable tblCuentas;
    // End of variables declaration//GEN-END:variables
}
