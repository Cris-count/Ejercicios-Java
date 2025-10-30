import java.text.DecimalFormat;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio11 {
    enum TipoProducto { PERECEDERO, NO_PERECEDERO }
    enum TipoConservacion { FRIO, AMBIENTE }
    enum MedioAlmacenamiento { NEVERA, CONGELADOR, ESTANTERIA, GUACAL }

    static double calcularCA(TipoConservacion tc, int pc, int pa, double volLitros, MedioAlmacenamiento ma) {
        // TODO: Reemplazar por las reglas reales (placeholder = 0)
        return 0.0;
    }

    static double calcularCE(TipoConservacion tc, double volLitros, MedioAlmacenamiento ma) {
        // TODO: Reemplazar por las reglas reales (placeholder = 0)
        return 0.0;
    }

    static double calcularPDP(TipoProducto tp, TipoConservacion tc, int pc, int pa, MedioAlmacenamiento ma) {
        // TODO: Reemplazar por las reglas reales (placeholder = 0)
        return 0.0;
    }

    static double calcularVRP(double cc, double ca, double ce, double pdp) {
        return (cc + ca + ce) * (1.0 + pdp);
    }

    static double calcularVRV(TipoProducto tp, double vrp) {
        double margen = (tp == TipoProducto.PERECEDERO) ? 0.40 : 0.20;
        return vrp * (1.0 + margen);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        DecimalFormat money = new DecimalFormat("$###,###,###");

        System.out.print("Costo de compra CC ($): ");
        double cc = sc.nextDouble();

        System.out.print("Tipo de producto (1=Perecedero, 2=No perecedero): ");
        int tpOpt = sc.nextInt();
        TipoProducto tp = (tpOpt == 1) ? TipoProducto.PERECEDERO : TipoProducto.NO_PERECEDERO;

        System.out.print("Tipo de conservación (1=Frio, 2=Ambiente): ");
        int tcOpt = sc.nextInt();
        TipoConservacion tc = (tcOpt == 1) ? TipoConservacion.FRIO : TipoConservacion.AMBIENTE;

        System.out.print("Periodo de Conservación PC (días): ");
        int pc = sc.nextInt();

        System.out.print("Periodo de Almacenamiento PA (días): ");
        int pa = sc.nextInt();

        System.out.print("Volumen VOL (litros): ");
        double vol = sc.nextDouble();

        System.out.print("Medio de almacenamiento (1=Nev., 2=Cong., 3=Estant., 4=Guacal): ");
        int maOpt = sc.nextInt();
        MedioAlmacenamiento ma = switch (maOpt) {
            case 1 -> MedioAlmacenamiento.NEVERA;
            case 2 -> MedioAlmacenamiento.CONGELADOR;
            case 3 -> MedioAlmacenamiento.ESTANTERIA;
            default -> MedioAlmacenamiento.GUACAL;
        };

        double ca = calcularCA(tc, pc, pa, vol, ma);
        double ce = calcularCE(tc, vol, ma);
        double pdp = calcularPDP(tp, tc, pc, pa, ma);

        double vrp = calcularVRP(cc, ca, ce, pdp);
        double vrv = calcularVRV(tp, vrp);

        System.out.println("\n----- RESUMEN -----");
        System.out.println("CC: " + money.format(Math.round(cc)));
        System.out.println("CA: " + money.format(Math.round(ca)));
        System.out.println("CE: " + money.format(Math.round(ce)));
        System.out.println("PDP: " + (int) Math.round(pdp * 100) + "%");
        System.out.println("VR_P: " + money.format(Math.round(vrp)));
        System.out.println("VR_V: " + money.format(Math.round(vrv)));

        if (ca == 0 && ce == 0 && pdp == 0) {
            System.out.println("\n⚠️ Nota: CA, CE y PDP están como placeholders.");
            System.out.println("Pásame las reglas exactas para completarlos.");
        }

        sc.close();
    }
}
