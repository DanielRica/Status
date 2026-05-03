public class enViaje implements IEstadoViaje{
    @Override
    public void aceptarViaje(viajeUber viaje) {
        System.out.println(" Viaje ya aceptado ");

    }

    @Override
    public void iniciarViaje(viajeUber viaje) {
        System.out.println("Viaje iniciado");
    }

    @Override
    public void terminarViaje(viajeUber viaje) {
        System.out.println("Viaje terminado");
        viaje.setEstado(new finalizado());
    }

}
