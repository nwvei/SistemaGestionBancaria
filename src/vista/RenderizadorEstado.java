/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author Adriel
 */
public class RenderizadorEstado extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionado,
            boolean conFoco, int fila, int columna) {
        super.getTableCellRendererComponent(tabla, valor, seleccionado, conFoco, fila, columna);
        String texto = valor == null ? "" : valor.toString();
        setToolTipText(texto.isEmpty() ? null : texto);
        switch (texto) {
            case "Activa":
            case "Aplicado":
            case "Aplicada":
                setForeground(new Color(22, 101, 52));
                break;
            case "Cerrada":
            case "Rechazado":
            case "Rechazada":
            case "Error":
                setForeground(new Color(185, 28, 28));
                break;
            case "Procesando":
                setForeground(new Color(37, 99, 235));
                break;
            case "Pendiente":
                setForeground(new Color(100, 116, 139));
                break;
            default:
                setForeground(seleccionado ? tabla.getSelectionForeground() : tabla.getForeground());
        }
        return this;
    }
}
