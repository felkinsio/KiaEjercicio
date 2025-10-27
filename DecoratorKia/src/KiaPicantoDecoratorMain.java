import AccesoriosKiaPicanto.RinesLujo;
import AccesoriosKiaPicanto.SensorParqueo;
import AccesoriosKiaPicanto.TapeteLindo;
import VersionesKia.GTLineAT;
import VersionesKia.KiaPicanto;
import VersionesKia.ZenithAT;

public class KiaPicantoDecoratorMain {
    public static void main(String[] args) {
        KiaPicanto miAuto = new ZenithAT();
        KiaPicanto mi2Auto = new GTLineAT();

        miAuto = new RinesLujo(miAuto);
        miAuto = new SensorParqueo(miAuto);
        miAuto = new TapeteLindo(miAuto);
        mi2Auto = new RinesLujo(mi2Auto);
        mi2Auto = new TapeteLindo(mi2Auto);

        System.out.println("LOS PRECIOS ESTAN EN PESOS COLOMBIANOS");
        System.out.println("Descripción: " + miAuto.descripcion());
        System.out.println("Costo total: $" + miAuto.costo());
        System.out.println("--------------------------------------------------------------------");
        System.out.println("Descripción: " + mi2Auto.descripcion());
        System.out.println("Costo total: $" + mi2Auto.costo());
    }
}
