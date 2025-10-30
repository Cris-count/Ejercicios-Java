import java.text.DecimalFormat;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio9 {
    // ----- Tarifas por peso -----
    public static double calcularTarifa(double kg) {
        if (kg < 100) return 20000;
        if (kg <= 150) return 25000;
        if (kg <= 200) return 30000;

        // > 200 kg: 35.000 + $2.000 por cada 10 kg adicionales (redondeo hacia arriba del bloque)
        double tarifa = 35000;
        double extra = kg - 200;
        int bloques10kg = (int) Math.ceil(extra / 10.0); // cuenta cada bloque (o fracción) de 10 kg
        tarifa += bloques10kg * 2000;
        return tarifa;
    }

    // ----- Descuento por valor de mercancía (si NO hay promoción) -----
    public static double porcentajeDescuento(double valorMercancia) {
        if (valorMercancia >= 300000 && valorMercancia <= 600000) return 0.10;
        if (valorMercancia > 600000 && valorMercancia <= 1000000) return 0.20;
        if (valorMercancia > 1000000) return 0.30;
        return 0.0;
    }

    // ----- Factor de promoción (si aplica; una promoción excluye descuentos) -----
    // pago: 1=Tarjeta propia del almacén, 2=Efectivo, 3=Otro
    public static double factorPromocion(int pago, String diaSemana, double valorMercancia) {
        boolean lunes = diaSemana.trim().equalsIgnoreCase("LUNES");
        if (lunes && pago == 1) return 0.50;                  // Lunes + tarjeta propia → paga 50%
        if (pago == 2 && valorMercancia > 1_000_000) return 0.60; // Efectivo y VM > 1.000.000 → 60%
        return 1.0; // sin promoción
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        DecimalFormat money = new DecimalFormat("$###,###,###");

        // ----- Entradas -----
        System.out.print("Peso de la mercancía (kg): ");
        double kg = sc.nextDouble();

        System.out.print("Valor de la mercancía ($): ");
        double valorMercancia = sc.nextDouble();
        sc.nextLine(); // limpiar salto

        System.out.print("Día de la semana (ej. LUNES): ");
        String dia = sc.nextLine().trim();

        System.out.println("Forma de pago: 1) Tarjeta propia  2) Efectivo  3) Otro");
        System.out.print("Seleccione (1-3): ");
        int pago = sc.nextInt();

        // ----- Cálculos -----
        double tarifaBase = calcularTarifa(kg);
        double factorPromo = factorPromocion(pago, dia, valorMercancia);

        double total, descuentoAplicado = 0.0;
        String etiquetaBeneficio;

        if (factorPromo < 1.0) {
            // Promoción activa → no se aplican descuentos
            total = tarifaBase * factorPromo;
            etiquetaBeneficio = "Promoción";
        } else {
            // Sin promoción → aplicar descuento por valor de mercancía
            double pDesc = porcentajeDescuento(valorMercancia);
            descuentoAplicado = tarifaBase * pDesc;
            total = tarifaBase - descuentoAplicado;
            etiquetaBeneficio = (pDesc > 0) ? "Descuento" : "Ninguno";
        }

        // ----- Salida -----
        System.out.println("\n----- RESUMEN DEL ENVÍO -----");
        System.out.println("Peso: " + kg + " kg");
        System.out.println("Valor de la mercancía: " + money.format(Math.round(valorMercancia)));
        System.out.println("Tarifa base: " + money.format(Math.round(tarifaBase)));
        if (factorPromo < 1.0) {
            System.out.println("Beneficio: " + etiquetaBeneficio + " (" + (int)(factorPromo * 100) + "% del costo)");
        } else {
            System.out.println("Beneficio: " + etiquetaBeneficio);
            if (descuentoAplicado > 0)
                System.out.println("Descuento aplicado: " + money.format(Math.round(descuentoAplicado)));
        }
        System.out.println("TOTAL A PAGAR: " + money.format(Math.round(total)));

        sc.close();
    }
}
