/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import controlador.ControladorPrincipal;

/**
 *
 * @author Adriel
 */
public class PanelMenu extends javax.swing.JPanel {

    private ControladorPrincipal controlador;

    public PanelMenu() {
        initComponents();
    }

    public void setControlador(ControladorPrincipal controlador) {
        this.controlador = controlador;
    }

    public void mostrarConexion(String mensaje) {
        lblConexion.setText(mensaje);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblMenu = new javax.swing.JLabel();
        panelTarjetas = new javax.swing.JPanel();
        btnClientes = new javax.swing.JButton();
        btnCuentas = new javax.swing.JButton();
        btnOperaciones = new javax.swing.JButton();
        btnHistorial = new javax.swing.JButton();
        lblConexion = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        lblMenu.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblMenu.setForeground(new java.awt.Color(30, 41, 59));
        lblMenu.setText("Menú principal");

        panelTarjetas.setBackground(new java.awt.Color(255, 255, 255));
        panelTarjetas.setLayout(new java.awt.GridLayout(2, 2, 16, 16));

        btnClientes.setBackground(new java.awt.Color(255, 255, 255));
        btnClientes.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24)));
        btnClientes.setFocusPainted(false);
        btnClientes.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnClientes.setForeground(new java.awt.Color(30, 41, 59));
        btnClientes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnClientes.setOpaque(true);
        btnClientes.setText("<html><div style='font-size:16px;color:#2563EB'><b>Clientes</b></div><br>Registrar, consultar, modificar y eliminar clientes.</html>");
        btnClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClientesActionPerformed(evt);
            }
        });
        panelTarjetas.add(btnClientes);

        btnCuentas.setBackground(new java.awt.Color(255, 255, 255));
        btnCuentas.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24)));
        btnCuentas.setFocusPainted(false);
        btnCuentas.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnCuentas.setForeground(new java.awt.Color(30, 41, 59));
        btnCuentas.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCuentas.setOpaque(true);
        btnCuentas.setText("<html><div style='font-size:16px;color:#0F766E'><b>Cuentas</b></div><br>Crear, consultar y cerrar cuentas bancarias.</html>");
        btnCuentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCuentasActionPerformed(evt);
            }
        });
        panelTarjetas.add(btnCuentas);

        btnOperaciones.setBackground(new java.awt.Color(255, 255, 255));
        btnOperaciones.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24)));
        btnOperaciones.setFocusPainted(false);
        btnOperaciones.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnOperaciones.setForeground(new java.awt.Color(30, 41, 59));
        btnOperaciones.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnOperaciones.setOpaque(true);
        btnOperaciones.setText("<html><div style='font-size:16px;color:#7C3AED'><b>Operaciones</b></div><br>Transacciones y procesamiento automático.</html>");
        btnOperaciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOperacionesActionPerformed(evt);
            }
        });
        panelTarjetas.add(btnOperaciones);

        btnHistorial.setBackground(new java.awt.Color(255, 255, 255));
        btnHistorial.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)), javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24)));
        btnHistorial.setFocusPainted(false);
        btnHistorial.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnHistorial.setForeground(new java.awt.Color(30, 41, 59));
        btnHistorial.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnHistorial.setOpaque(true);
        btnHistorial.setText("<html><div style='font-size:16px;color:#B45309'><b>Historial</b></div><br>Consultar y filtrar movimientos bancarios.</html>");
        btnHistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistorialActionPerformed(evt);
            }
        });
        panelTarjetas.add(btnHistorial);

        lblConexion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblConexion.setForeground(new java.awt.Color(100, 116, 139));
        lblConexion.setText("Comprobando conexión...");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(80, 80, 80)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMenu)
                    .addComponent(panelTarjetas, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE)
                    .addComponent(lblConexion))
                .addGap(80, 80, 80))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblMenu)
                .addGap(20, 20, 20)
                .addComponent(panelTarjetas, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                .addGap(20, 20, 20)
                .addComponent(lblConexion)
                .addGap(30, 30, 30))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        controlador.mostrarClientes();
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnCuentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCuentasActionPerformed
        controlador.mostrarCuentas();
    }//GEN-LAST:event_btnCuentasActionPerformed

    private void btnOperacionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOperacionesActionPerformed
        controlador.mostrarOperaciones();
    }//GEN-LAST:event_btnOperacionesActionPerformed

    private void btnHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialActionPerformed
        controlador.mostrarHistorial();
    }//GEN-LAST:event_btnHistorialActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnCuentas;
    private javax.swing.JButton btnHistorial;
    private javax.swing.JButton btnOperaciones;
    private javax.swing.JLabel lblConexion;
    private javax.swing.JLabel lblMenu;
    private javax.swing.JPanel panelTarjetas;
    // End of variables declaration//GEN-END:variables
}
