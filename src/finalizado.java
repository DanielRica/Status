public class finalizado implements IEstadoViaje{
    @Override
    public void aceptarViaje(viajeUber viaje) {
        System.out.println("Acción inválida, viaje terminado");
    }

    @Override
    public void iniciarViaje(viajeUber viaje) {
        System.out.println("Acción inválida, viaje terminado");
    }

    @Override
    public void terminarViaje(viajeUber viaje) {
        System.out.println("viaje terminado");
    }
}
