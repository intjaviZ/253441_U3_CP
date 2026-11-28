package tramites.enums;

public enum TipoTramite {
    LICENCIA_CONDUCIR(1, "Licencia de conducir"),
    PERMISO_NEGOCIO(2, "Permiso para negocio"),
    PAGO_PREDIAL(3, "Pago de predial");

    private final int prefijo;
    private final String descripcion;

    TipoTramite(int prefijo, String descripcion) {
        this.prefijo = prefijo;
        this.descripcion = descripcion;
    }

    public int getPrefijo() {
        return prefijo;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
