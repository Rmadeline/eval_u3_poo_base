public class ServicioRecepcionMp {
    private final ValidadorRecepcionMp validador;
    private final NotificadorRecepcion notificador;

    public ServicioRecepcionMp(ValidadorRecepcionMp validador, NotificadorRecepcion notificador) {
        this.validador = validador;
        this.notificador = notificador;
    }

    /**
     * TODO 2: Registrar el lote controlando excepciones especificas.
     * - Invocar validador.validar(detalle) dentro de un bloque try.
     * - Si es valido: agregar detalle a recepcion, notificar con notificador.notificar(...)
     *   y retornar true.
     * - Capturar por separado PesoFueraDeRangoException y DatosRecepcionInvalidosException
     *   (sin catch vacio ni catch generico Exception), informar en una linea y retornar false.
     */
    public boolean registrarLote(Recepcion recepcion, RecepcionDetalle detalle) {
        if (recepcion == null) {
            System.out.println("Recepcion nula: no se puede registrar el lote.");
            return false;
        }
        try {
            validador.validar(detalle);
            recepcion.agregarDetalle(detalle); // AJUSTAR al metodo real de Recepcion
            notificador.notificar(detalle);    // AJUSTAR a la firma real de NotificadorRecepcion
            return true;
        } catch (PesoFueraDeRangoException excepcionRango) {
            System.out.println("Error de rango: " + excepcionRango.getMessage());
            return false;
        } catch (DatosRecepcionInvalidosException excepcionDatos) {
            System.out.println("Datos invalidos: " + excepcionDatos.getMessage());
            return false;
        }
    }
}
