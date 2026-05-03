public class viajeUber {
    private IEstadoViaje estado;

    public viajeUber(){
        estado = new esperandoConductor();
    }

    public void setEstado(IEstadoViaje estado){
        this.estado = estado;
    }

    public void aceptarViaje (){
        estado.aceptarViaje(this);
    }

    public void iniciarViaje (){
        estado.iniciarViaje(this);
    }

    public void terminarVije (){
        estado.terminarViaje(this);
    }
}
