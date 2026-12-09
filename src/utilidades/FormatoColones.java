/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;

import excepciones.DatosInvalidosException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

/**
 *
 * @author Adriel
 */
public class FormatoColones {

    public static String formatear(BigDecimal monto) {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols();
        simbolos.setGroupingSeparator('.');
        simbolos.setDecimalSeparator(',');
        DecimalFormat formato = new DecimalFormat("#,##0.00", simbolos);
        return "₡" + formato.format(monto);
    }

    public static BigDecimal convertir(String texto) throws DatosInvalidosException {
        String valor = texto.replace("₡", "").replace(" ", "");
        if (valor.isEmpty()) {
            throw new DatosInvalidosException("Ingrese el monto.");
        }
        if (valor.matches("[1-9]\\d{0,2}(\\.\\d{3})+(,\\d{1,2})?")) {
            valor = valor.replace(".", "").replace(",", ".");
        } else if (valor.matches("\\d+([.,]\\d{1,2})?")) {
            valor = valor.replace(",", ".");
        } else {
            throw new DatosInvalidosException("Monto inválido. Use un número positivo con máximo dos decimales, "
                    + "por ejemplo 15000 o 15000,50.");
        }
        BigDecimal monto = new BigDecimal(valor);
        Validador.validarMonto(monto);
        return monto;
    }
}
