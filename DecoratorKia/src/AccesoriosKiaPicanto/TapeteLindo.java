package AccesoriosKiaPicanto;
import VersionesKia.KiaPicanto;


public class TapeteLindo extends AccesoriosDecorator{

    public TapeteLindo(KiaPicanto kiaPicanto) {
        super(kiaPicanto);
    }

    @Override
    public String descripcion() {
        return kiaPicanto.descripcion() + " + Tapete lindo";
    }

    @Override
    public double costo() {
        return kiaPicanto.costo() + 92000;
    }

    
}