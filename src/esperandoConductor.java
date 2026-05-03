public class esperandoConductor  implements IEstadoViaje{
    @Override
    public void aceptarViaje(viajeUber viaje) {
        System.out.println("Viaje aceptado");
        viaje.setEstado(new enViaje());
    }

    @Override
    public void iniciarViaje(viajeUber viaje) {
        System.out.println(" Recoja al cliente primero ");
    }

    @Override
    public void terminarViaje(viajeUber viaje) {
        System.out.println("Acción invalida ");
    }

}
