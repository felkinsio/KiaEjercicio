package AccesoriosKiaPicanto;

import VersionesKia.KiaPicanto;

public class RinesLujo extends AccesoriosDecorator {

    public RinesLujo(KiaPicanto kiaPicanto) {
        super(kiaPicanto);
    }

    @Override
    public String descripcion() {
        return kiaPicanto.descripcion() + " + Rines de Lujo";
    }

    @Override
    public double costo() {
        return kiaPicanto.costo() + 500000 * 4; //si se compra un rin por cada llanta, si no no se multipica por 4
    }
}
