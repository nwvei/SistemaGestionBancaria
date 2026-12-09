/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import controlador.ControladorPrincipal;
import java.awt.CardLayout;

/**
 *
 * @author Adriel
 */
public class VentanaPrincipal extends javax.swing.JFrame {

    private ControladorPrincipal controlador;

    public VentanaPrincipal() {
        initComponents();
    }

    public void setControlador(ControladorPrincipal controlador) {
        this.controlador = controlador;
    }

    public void mostrarPanel(String nombre, String titulo) {
        CardLayout tarjetas = (CardLayout) panelContenido.getLayout();
        tarjetas.show(panelContenido, nombre);
        lblModulo.setText(titulo);
        btnMenu.setVisible(!nombre.equals("menu"));
    }

    public PanelMenu getPanelMenu() {
        return panelMenu;
    }

    public PanelClientes getPanelClientes() {
        return panelClientes;
    }

    public PanelCuentas getPanelCuentas() {
        return panelCuentas;
    }

    public PanelOperaciones getPanelOperaciones() {
        return panelOperaciones;
    }

    public PanelHistorial getPanelHistorial() {
        return panelHistorial;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelEncabezado = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblModulo = new javax.swing.JLabel();
        btnMenu = new javax.swing.JButton();
        panelContenido = new javax.swing.JPanel();
        panelMenu = new vista.PanelMenu();
        panelClientes = new vista.PanelClientes();
        panelCuentas = new vista.PanelCuentas();
        panelOperaciones = new vista.PanelOperaciones();
        panelHistorial = new vista.PanelHistorial();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Banca Digital - Sistema de gestión bancaria");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        panelEncabezado.setBackground(new java.awt.Color(23, 54, 94));

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("BANCA DIGITAL");

        lblModulo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblModulo.setForeground(new java.awt.Color(255, 255, 255));
        lblModulo.setText("Sistema de gestión bancaria");

        btnMenu.setBackground(new java.awt.Color(255, 255, 255));
        btnMenu.setFocusPainted(false);
        btnMenu.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(23, 54, 94));
        btnMenu.setOpaque(true);
        btnMenu.setText("Menú principal");
        btnMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelEncabezadoLayout = new javax.swing.GroupLayout(panelEncabezado);
        panelEncabezado.setLayout(panelEncabezadoLayout);
        panelEncabezadoLayout.setHorizontalGroup(
            panelEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEncabezadoLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(panelEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo)
                    .addComponent(lblModulo))
                .addGap(20, 461, Short.MAX_VALUE)
                .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        panelEncabezadoLayout.setVerticalGroup(
            panelEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelEncabezadoLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(panelEncabezadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelEncabezadoLayout.createSequentialGroup()
                        .addComponent(lblTitulo)
                        .addGap(2, 2, 2)
                        .addComponent(lblModulo))
                    .addComponent(btnMenu, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10))
        );

        getContentPane().add(panelEncabezado, java.awt.BorderLayout.NORTH);

        panelContenido.setPreferredSize(new java.awt.Dimension(1200, 600));
        panelContenido.setLayout(new java.awt.CardLayout());
        panelContenido.add(panelMenu, "menu");
        panelContenido.add(panelClientes, "clientes");
        panelContenido.add(panelCuentas, "cuentas");
        panelContenido.add(panelOperaciones, "operaciones");
        panelContenido.add(panelHistorial, "historial");

        getContentPane().add(panelContenido, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        controlador.cerrarAplicacion();
    }//GEN-LAST:event_formWindowClosing

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        controlador.mostrarMenu();
    }//GEN-LAST:event_btnMenuActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMenu;
    private javax.swing.JLabel lblModulo;
    private javax.swing.JLabel lblTitulo;
    private vista.PanelClientes panelClientes;
    private javax.swing.JPanel panelContenido;
    private vista.PanelCuentas panelCuentas;
    private javax.swing.JPanel panelEncabezado;
    private vista.PanelHistorial panelHistorial;
    private vista.PanelMenu panelMenu;
    private vista.PanelOperaciones panelOperaciones;
    // End of variables declaration//GEN-END:variables
}
