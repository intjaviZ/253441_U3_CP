package tramites;

import tramites.enums.EstatusTramite;
import tramites.enums.TipoTramite;

public class Tramite implements Comparable<Tramite> {
    private int folio;
    private String nombrePersona;
    private TipoTramite tipo;
    private EstatusTramite estatus;

    public Tramite(int folio, String nombrePersona, TipoTramite tipo, EstatusTramite estatus) {
        this.folio = folio;
        this.nombrePersona = nombrePersona;
        this.tipo = tipo;
        this.estatus = estatus;
    }

    public Tramite(int folio) {
        this.folio = folio;
    }

    public int getFolio() {
        return folio;
    }

    public String getNombrePersona() {
        return nombrePersona;
    }

    public TipoTramite getTipo() {
        return tipo;
    }

    public EstatusTramite getEstatus() {
        return estatus;
    }

    public void setEstatus(EstatusTramite estatus) {
        this.estatus = estatus;
    }

    @Override
    public int compareTo(Tramite otro) {
        return Integer.compare(this.folio, otro.folio);
    }

    @Override
    public String toString() {
        return String.format("Folio: %d | Solicitante: %-20s | Trámite: %-22s | Estatus: %s",
                folio, nombrePersona, tipo.getDescripcion(), estatus);
    }
}