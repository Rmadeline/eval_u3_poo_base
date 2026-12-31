public class ValidadorRecepcionMp {
    public static final double PESO_MINIMO_PERMITIDO = 0.0;
    public static final double PESO_CERO = 0.0;

    /**
     * TODO 1: Implementar validacion defensiva con clausulas de guarda.
     * Reemplace las validaciones silenciosas de la Unidad 1 lanzando:
     * - DatosRecepcionInvalidosException si detalle, producto o balanza son null,
     *   si especie o nombre estan vacios, o si peso <= PESO_MINIMO_PERMITIDO.
     * - PesoFueraDeRangoException si el peso es menor que producto.getPesoMinimo()
     *   o mayor que producto.getPesoMaximo().
     */
    public void validar(RecepcionDetalle detalle) throws RecepcionMpException {
        if (detalle == null) {
            throw new DatosRecepcionInvalidosException("El detalle de recepcion no puede ser nulo.");
        }

        var producto = detalle.getProducto(); // AJUSTAR si el getter tiene otro nombre
        var balanza = detalle.getBalanza();   // AJUSTAR si el getter tiene otro nombre
        if (producto == null || balanza == null) {
            throw new DatosRecepcionInvalidosException("Producto y balanza son obligatorios.");
        }

        String especie = producto.getEspecie(); // AJUSTAR si el getter tiene otro nombre
        String nombre = producto.getNombre();   // AJUSTAR si el getter tiene otro nombre
        if (especie == null || especie.isBlank() || nombre == null || nombre.isBlank()) {
            throw new DatosRecepcionInvalidosException("Especie y nombre del producto son obligatorios.");
        }

        double peso = detalle.getPeso(); // AJUSTAR si el getter tiene otro nombre
        if (peso <= PESO_MINIMO_PERMITIDO || peso <= PESO_CERO) {
            throw new DatosRecepcionInvalidosException("El peso debe ser mayor al minimo permitido.");
        }

        if (peso < producto.getPesoMinimo() || peso > producto.getPesoMaximo()) {
            throw new PesoFueraDeRangoException("El peso esta fuera del rango permitido.");
        }
    }
}
