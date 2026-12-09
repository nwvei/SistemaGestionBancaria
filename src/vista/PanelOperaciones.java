/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import controlador.ControladorOperacion;
import controlador.ControladorSolicitud;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.table.DefaultTableModel;
import modelo.Cuenta;
import modelo.Solicitud;
import modelo.TipoOperacion;
import utilidades.FormatoColones;

/**
 *
 * @author Adriel
 */
public class PanelOperaciones extends javax.swing.JPanel {

    private ControladorOperacion operacion;
    private ControladorSolicitud solicitud;
    private boolean accionesHabilitadas = true;

    public PanelOperaciones() {
        initComponents();
        tblSolicitudes.setDefaultRenderer(Object.class, new RenderizadorEstado());
        tblSolicitudes.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblSolicitudes.getColumnModel().getColumn(0).setPreferredWidth(28);
        tblSolicitudes.getColumnModel().getColumn(1).setPreferredWidth(95);
        tblSolicitudes.getColumnModel().getColumn(2).setPreferredWidth(150);
        tblSolicitudes.getColumnModel().getColumn(3).setPreferredWidth(150);
        tblSolicitudes.getColumnModel().getColumn(4).setPreferredWidth(90);
        tblSolicitudes.getColumnModel().getColumn(5).setPreferredWidth(75);
        tblSolicitudes.getColumnModel().getColumn(6).setPreferredWidth(35);
        tblSolicitudes.getColumnModel().getColumn(7).setPreferredWidth(215);
    }

    public void setControladores(ControladorOperacion operacion, ControladorSolicitud solicitud) {
        this.operacion = operacion;
        this.solicitud = solicitud;
    }

    public TipoOperacion getTipoOperacion() {
        if (btnRetiro.isSelected()) {
            return TipoOperacion.RETIRO;
        }
        if (btnTransferencia.isSelected()) {
            return TipoOperacion.TRANSFERENCIA;
        }
        return TipoOperacion.DEPOSITO;
    }

    public Cuenta getCuentaOrigen() {
        return (Cuenta) cmbOrigen.getSelectedItem();
    }

    public Cuenta getCuentaDestino() {
        return (Cuenta) cmbDestino.getSelectedItem();
    }

    public String getMonto() {
        return txtMonto.getText().trim();
    }

    public void limpiarMonto() {
        txtMonto.setText("");
    }

    public boolean isSimularError() {
        return chkSimular.isSelected();
    }

    public boolean isPruebaControlada() {
        return chkPrueba.isSelected();
    }

    public int getFilaSolicitud() {
        return tblSolicitudes.getSelectedRow();
    }

    public void adaptarCampos(TipoOperacion tipo) {
        lblOrigen.setVisible(tipo.usaOrigen());
        cmbOrigen.setVisible(tipo.usaOrigen());
        lblSaldoOrigen.setVisible(tipo.usaOrigen());
        lblDestino.setVisible(tipo.usaDestino());
        cmbDestino.setVisible(tipo.usaDestino());
        lblSaldoDestino.setVisible(tipo.usaDestino());
        chkSimular.setVisible(tipo == TipoOperacion.TRANSFERENCIA);
        if (tipo != TipoOperacion.TRANSFERENCIA) {
            chkSimular.setSelected(false);
        }
        actualizarBotonAgregar();
    }

    public void mostrarCuentas(ArrayList<Cuenta> cuentas) {
        cargarCombo(cmbOrigen, cuentas, 0);
        cargarCombo(cmbDestino, cuentas, 1);
        mostrarSaldos();
    }

    private void cargarCombo(JComboBox<Cuenta> combo, ArrayList<Cuenta> cuentas, int posicionInicial) {
        Cuenta anterior = (Cuenta) combo.getSelectedItem();
        int posicion = Math.min(posicionInicial, cuentas.size() - 1);
        combo.removeAllItems();
        for (int i = 0; i < cuentas.size(); i++) {
            combo.addItem(cuentas.get(i));
            if (anterior != null && anterior.getIdCuenta() == cuentas.get(i).getIdCuenta()) {
                posicion = i;
            }
        }
        combo.setSelectedIndex(posicion);
    }

    public void mostrarSaldos() {
        lblSaldoOrigen.setText(textoSaldo(getCuentaOrigen()));
        lblSaldoDestino.setText(textoSaldo(getCuentaDestino()));
    }

    private String textoSaldo(Cuenta cuenta) {
        if (cuenta == null) {
            return "No hay cuentas activas";
        }
        return "Saldo disponible: " + FormatoColones.formatear(cuenta.getSaldo());
    }

    public void mostrarSolicitudes(ArrayList<Solicitud> solicitudes) {
        int fila = tblSolicitudes.getSelectedRow();
        DefaultTableModel modelo = (DefaultTableModel) tblSolicitudes.getModel();
        modelo.setRowCount(0);
        for (Solicitud item : solicitudes) {
            modelo.addRow(new Object[]{item.getId(), item.getTipo().getDescripcion(), textoCuenta(item.getOrigen()),
                textoCuenta(item.getDestino()), FormatoColones.formatear(item.getMonto()),
                item.getEstado().getDescripcion(), item.getHilo().replace("Hilo ", ""), item.getResultado()});
        }
        if (fila >= 0 && fila < modelo.getRowCount()) {
            tblSolicitudes.setRowSelectionInterval(fila, fila);
        }
    }

    private String textoCuenta(Cuenta cuenta) {
        if (cuenta == null) {
            return "—";
        }
        return cuenta.getEtiqueta();
    }

    public void mostrarEstadoProceso(String mensaje) {
        lblProceso.setText(mensaje);
    }

    public void habilitarAcciones(boolean habilitar) {
        accionesHabilitadas = habilitar;
        btnEjecutar.setEnabled(habilitar);
        btnIniciar.setEnabled(habilitar);
        btnQuitar.setEnabled(habilitar);
        chkPrueba.setEnabled(habilitar);
        actualizarBotonAgregar();
    }

    private void actualizarBotonAgregar() {
        btnAgregar.setEnabled(accionesHabilitadas && !chkSimular.isSelected());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grupoTipo = new javax.swing.ButtonGroup();
        lblTipo = new javax.swing.JLabel();
        btnDeposito = new javax.swing.JToggleButton();
        btnRetiro = new javax.swing.JToggleButton();
        btnTransferencia = new javax.swing.JToggleButton();
        lblOrigen = new javax.swing.JLabel();
        cmbOrigen = new javax.swing.JComboBox<>();
        lblSaldoOrigen = new javax.swing.JLabel();
        lblDestino = new javax.swing.JLabel();
        cmbDestino = new javax.swing.JComboBox<>();
        lblSaldoDestino = new javax.swing.JLabel();
        lblMonto = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        chkSimular = new javax.swing.JCheckBox();
        btnEjecutar = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        lblSolicitudes = new javax.swing.JLabel();
        scrSolicitudes = new javax.swing.JScrollPane();
        tblSolicitudes = new javax.swing.JTable();
        chkPrueba = new javax.swing.JCheckBox();
        btnIniciar = new javax.swing.JButton();
        btnQuitar = new javax.swing.JButton();
        lblProceso = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        lblTipo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblTipo.setForeground(new java.awt.Color(30, 41, 59));
        lblTipo.setText("Tipo de operación");

        btnDeposito.setBackground(new java.awt.Color(255, 255, 255));
        grupoTipo.add(btnDeposito);
        btnDeposito.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDeposito.setForeground(new java.awt.Color(30, 41, 59));
        btnDeposito.setSelected(true);
        btnDeposito.setText("Depósito");
        btnDeposito.setFocusPainted(false);
        btnDeposito.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDepositoActionPerformed(evt);
            }
        });

        btnRetiro.setBackground(new java.awt.Color(255, 255, 255));
        grupoTipo.add(btnRetiro);
        btnRetiro.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRetiro.setForeground(new java.awt.Color(30, 41, 59));
        btnRetiro.setText("Retiro");
        btnRetiro.setFocusPainted(false);
        btnRetiro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRetiroActionPerformed(evt);
            }
        });

        btnTransferencia.setBackground(new java.awt.Color(255, 255, 255));
        grupoTipo.add(btnTransferencia);
        btnTransferencia.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTransferencia.setForeground(new java.awt.Color(30, 41, 59));
        btnTransferencia.setText("Transferencia");
        btnTransferencia.setFocusPainted(false);
        btnTransferencia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTransferenciaActionPerformed(evt);
            }
        });

        lblOrigen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblOrigen.setForeground(new java.awt.Color(30, 41, 59));
        lblOrigen.setText("Cuenta de origen");

        cmbOrigen.setBackground(new java.awt.Color(255, 255, 255));
        cmbOrigen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbOrigen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbOrigenActionPerformed(evt);
            }
        });

        lblSaldoOrigen.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSaldoOrigen.setForeground(new java.awt.Color(100, 116, 139));
        lblSaldoOrigen.setText(" ");

        lblDestino.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblDestino.setForeground(new java.awt.Color(30, 41, 59));
        lblDestino.setText("Cuenta de destino");

        cmbDestino.setBackground(new java.awt.Color(255, 255, 255));
        cmbDestino.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbDestino.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDestinoActionPerformed(evt);
            }
        });

        lblSaldoDestino.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSaldoDestino.setForeground(new java.awt.Color(100, 116, 139));
        lblSaldoDestino.setText(" ");

        lblMonto.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblMonto.setForeground(new java.awt.Color(30, 41, 59));
        lblMonto.setText("Monto en colones");

        txtMonto.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        chkSimular.setBackground(new java.awt.Color(255, 255, 255));
        chkSimular.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chkSimular.setForeground(new java.awt.Color(30, 41, 59));
        chkSimular.setText("Simular error en transferencia");
        chkSimular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkSimularActionPerformed(evt);
            }
        });

        btnEjecutar.setBackground(new java.awt.Color(22, 101, 52));
        btnEjecutar.setBorderPainted(false);
        btnEjecutar.setFocusPainted(false);
        btnEjecutar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnEjecutar.setForeground(new java.awt.Color(255, 255, 255));
        btnEjecutar.setOpaque(true);
        btnEjecutar.setText("Ejecutar operación");
        btnEjecutar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEjecutarActionPerformed(evt);
            }
        });

        btnAgregar.setBackground(new java.awt.Color(37, 99, 235));
        btnAgregar.setBorderPainted(false);
        btnAgregar.setFocusPainted(false);
        btnAgregar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setOpaque(true);
        btnAgregar.setText("Agregar solicitud");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        lblSolicitudes.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblSolicitudes.setForeground(new java.awt.Color(30, 41, 59));
        lblSolicitudes.setText("Procesamiento de solicitudes");

        tblSolicitudes.setFillsViewportHeight(true);
        tblSolicitudes.getTableHeader().setReorderingAllowed(false);
        tblSolicitudes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Operación", "Origen", "Destino", "Monto", "Estado", "Hilo", "Resultado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSolicitudes.setRowHeight(26);
        tblSolicitudes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrSolicitudes.setViewportView(tblSolicitudes);

        chkPrueba.setBackground(new java.awt.Color(255, 255, 255));
        chkPrueba.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chkPrueba.setForeground(new java.awt.Color(30, 41, 59));
        chkPrueba.setText("Prueba controlada de dos retiros concurrentes");

        btnIniciar.setBackground(new java.awt.Color(22, 101, 52));
        btnIniciar.setBorderPainted(false);
        btnIniciar.setFocusPainted(false);
        btnIniciar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnIniciar.setForeground(new java.awt.Color(255, 255, 255));
        btnIniciar.setOpaque(true);
        btnIniciar.setText("Iniciar procesamiento");
        btnIniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarActionPerformed(evt);
            }
        });

        btnQuitar.setBackground(new java.awt.Color(185, 28, 28));
        btnQuitar.setBorderPainted(false);
        btnQuitar.setFocusPainted(false);
        btnQuitar.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnQuitar.setForeground(new java.awt.Color(255, 255, 255));
        btnQuitar.setOpaque(true);
        btnQuitar.setText("Quitar solicitud");
        btnQuitar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarActionPerformed(evt);
            }
        });

        lblProceso.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblProceso.setForeground(new java.awt.Color(100, 116, 139));
        lblProceso.setText("Sin procesamiento en curso.");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTipo)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnDeposito, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(4, 4, 4)
                        .addComponent(btnRetiro, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(4, 4, 4)
                        .addComponent(btnTransferencia, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblOrigen)
                    .addComponent(cmbOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSaldoOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblDestino)
                    .addComponent(cmbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSaldoDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblMonto)
                    .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chkSimular)
                    .addComponent(btnEjecutar, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSolicitudes)
                    .addComponent(scrSolicitudes, javax.swing.GroupLayout.DEFAULT_SIZE, 810, Short.MAX_VALUE)
                    .addComponent(chkPrueba)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnIniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btnQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblProceso, javax.swing.GroupLayout.DEFAULT_SIZE, 810, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTipo)
                        .addGap(4, 4, 4)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnDeposito, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnRetiro, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnTransferencia, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(10, 10, 10)
                        .addComponent(lblOrigen)
                        .addGap(4, 4, 4)
                        .addComponent(cmbOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2)
                        .addComponent(lblSaldoOrigen)
                        .addGap(8, 8, 8)
                        .addComponent(lblDestino)
                        .addGap(4, 4, 4)
                        .addComponent(cmbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2)
                        .addComponent(lblSaldoDestino)
                        .addGap(8, 8, 8)
                        .addComponent(lblMonto)
                        .addGap(4, 4, 4)
                        .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(chkSimular)
                        .addGap(10, 10, 10)
                        .addComponent(btnEjecutar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSolicitudes)
                        .addGap(8, 8, 8)
                        .addComponent(scrSolicitudes, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE)
                        .addGap(10, 10, 10)
                        .addComponent(chkPrueba)
                        .addGap(8, 8, 8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnIniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8, 8, 8)
                        .addComponent(lblProceso)))
                .addGap(12, 12, 12))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnDepositoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepositoActionPerformed
        operacion.cambiarTipo();
    }//GEN-LAST:event_btnDepositoActionPerformed

    private void btnRetiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetiroActionPerformed
        operacion.cambiarTipo();
    }//GEN-LAST:event_btnRetiroActionPerformed

    private void btnTransferenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTransferenciaActionPerformed
        operacion.cambiarTipo();
    }//GEN-LAST:event_btnTransferenciaActionPerformed

    private void cmbOrigenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbOrigenActionPerformed
        mostrarSaldos();
    }//GEN-LAST:event_cmbOrigenActionPerformed

    private void cmbDestinoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDestinoActionPerformed
        mostrarSaldos();
    }//GEN-LAST:event_cmbDestinoActionPerformed

    private void chkSimularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkSimularActionPerformed
        actualizarBotonAgregar();
    }//GEN-LAST:event_chkSimularActionPerformed

    private void btnEjecutarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEjecutarActionPerformed
        operacion.ejecutar();
        chkSimular.setSelected(false);
        actualizarBotonAgregar();
    }//GEN-LAST:event_btnEjecutarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        solicitud.agregar();
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarActionPerformed
        solicitud.iniciar();
    }//GEN-LAST:event_btnIniciarActionPerformed

    private void btnQuitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarActionPerformed
        solicitud.quitar();
    }//GEN-LAST:event_btnQuitarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JToggleButton btnDeposito;
    private javax.swing.JButton btnEjecutar;
    private javax.swing.JButton btnIniciar;
    private javax.swing.JButton btnQuitar;
    private javax.swing.JToggleButton btnRetiro;
    private javax.swing.JToggleButton btnTransferencia;
    private javax.swing.JCheckBox chkPrueba;
    private javax.swing.JCheckBox chkSimular;
    private javax.swing.JComboBox<modelo.Cuenta> cmbDestino;
    private javax.swing.JComboBox<modelo.Cuenta> cmbOrigen;
    private javax.swing.ButtonGroup grupoTipo;
    private javax.swing.JLabel lblDestino;
    private javax.swing.JLabel lblMonto;
    private javax.swing.JLabel lblOrigen;
    private javax.swing.JLabel lblProceso;
    private javax.swing.JLabel lblSaldoDestino;
    private javax.swing.JLabel lblSaldoOrigen;
    private javax.swing.JLabel lblSolicitudes;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JScrollPane scrSolicitudes;
    private javax.swing.JTable tblSolicitudes;
    private javax.swing.JTextField txtMonto;
    // End of variables declaration//GEN-END:variables
}
