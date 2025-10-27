package AccesoriosKiaPicanto;

import VersionesKia.KiaPicanto;

public class SensorParqueo extends AccesoriosDecorator{
    
    public SensorParqueo(KiaPicanto kiaPicanto){
        super(kiaPicanto);
    }

    @Override
    public String descripcion(){
        return kiaPicanto.descripcion() + " + Sensor de parqueo";
    }

    @Override
    public double costo(){
        return kiaPicanto.costo() + 150000;
    }
}
