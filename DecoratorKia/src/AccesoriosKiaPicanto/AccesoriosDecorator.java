package AccesoriosKiaPicanto;

import VersionesKia.KiaPicanto;

public abstract class AccesoriosDecorator extends KiaPicanto {
    protected KiaPicanto kiaPicanto;

    public AccesoriosDecorator(KiaPicanto kiaPicanto) {
        this.kiaPicanto = kiaPicanto;
    }

    public abstract String descripcion();
}